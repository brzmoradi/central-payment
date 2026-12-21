package ir.tamin.finance.payment.service.file.bank.melli;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.melli.MelliBankControlIranianDTO;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileExtentionEnum;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.melli.MelliBankFileProcessorMapper;
import ir.tamin.finance.payment.service.file.BankFileStreamGenerator;
import ir.tamin.finance.payment.service.file.stream.FixedWidthField;
import ir.tamin.finance.payment.service.file.stream.FixedWidthFileStreamWriter;
import ir.tamin.finance.payment.service.file.stream.StreamingExportPipeline;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;


@Service
@RequiredArgsConstructor
@Slf4j
public class MelliControlBankIranianStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, MelliBankControlIranianDTO> {

    private final MelliBankFileProcessorMapper melliBankFileMapper;

    @Override
    public GeneratedFileDTO write(Iterator<MelliBankControlIranianDTO> iterator, String summaryLine) throws IOException {

        FixedWidthFileStreamWriter<MelliBankControlIranianDTO> writer =
                new FixedWidthFileStreamWriter<>(
                        buildFields(),
                        MelliBankControlIranianDTO::getAmount,
                        StandardCharsets.UTF_8,
                        null,
                        null,
                        FileExtentionEnum.TEXT
                );

        StreamingExportPipeline<MelliBankControlIranianDTO> pipeline =
                new StreamingExportPipeline<>(writer, true);

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            String fileName = getFileName();
            pipeline.export(iterator, baos, fileName);
            baos.flush();

            StreamStats stats = writer.getStats();
            return GeneratedFileDTO.builder()
                    .fileContent(baos.toByteArray())
                    .fileName(fileName + "." + writer.getExtension().getValue())
                    .fileStatus(FileStatusEnum.SUCCESS)
                    .fileType(getFileType())
                    .sumAmount(stats.getSum())
                    .count(stats.getCount())
                    .build();
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            return GeneratedFileDTO.builder()
                    .fileType(getFileType())
                    .fileStatus(FileStatusEnum.ERROR)
                    .build();
        }
    }

    @Override
    public Function<PaymentQueryBankFileDTO, MelliBankControlIranianDTO> getMapper() {
        return melliBankFileMapper::mapIranian;
    }

    @Override
    public String getFileName() {
        return "melli_iranian_control_" + System.currentTimeMillis();
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.MELLI;
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.CONTROL_IRANIAN_FILE;
    }


    private List<FixedWidthField<MelliBankControlIranianDTO>> buildFields() {
        AtomicLong rowCounter = new AtomicLong(1);
        return List.of(
                new FixedWidthField<>(dto -> rowCounter.getAndIncrement(),
                        5,
                        '0',
                        true),
                new FixedWidthField<>(MelliBankControlIranianDTO::getAccountNumber, 13, '0', true),
                new FixedWidthField<>(MelliBankControlIranianDTO::getAmount, 15, '0', true),
                new FixedWidthField<>(dto -> "", 15, '0', true),
                new FixedWidthField<>(dto -> "", 1, '/', true),
                new FixedWidthField<>(MelliBankControlIranianDTO::getNationalCode, 10, '0', true)
        );
    }
}
