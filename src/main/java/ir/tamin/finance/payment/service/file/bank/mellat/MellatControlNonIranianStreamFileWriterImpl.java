package ir.tamin.finance.payment.service.file.bank.mellat;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.mellat.MellatBankControlNonIranianDTO;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.mellat.MellatBankFileProcessorMapper;
import ir.tamin.finance.payment.service.file.BankFileStreamGenerator;
import ir.tamin.finance.payment.service.file.stream.ExcelFileStreamWriter;
import ir.tamin.finance.payment.service.file.stream.StreamingExportPipeline;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.function.Function;


@Service
@RequiredArgsConstructor
@Slf4j
public class MellatControlNonIranianStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, MellatBankControlNonIranianDTO> {

    private final MellatBankFileProcessorMapper mellatMapper;

    @Override
    public GeneratedFileDTO write(Iterator<MellatBankControlNonIranianDTO> iterator, String summaryLine) throws IOException {

        ExcelFileStreamWriter<MellatBankControlNonIranianDTO> streamWriter =
                new ExcelFileStreamWriter<>(
                        "sheet1",
                        MellatBankControlNonIranianDTO.class,
                        5000,
                        MellatBankControlNonIranianDTO::getAmount
                );

        StreamingExportPipeline<MellatBankControlNonIranianDTO> pipeline =
                new StreamingExportPipeline<>(streamWriter, true);

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

            String fileName = getFileName();

            pipeline.export(iterator, baos, fileName);

            baos.flush();

            StreamStats stats = streamWriter.getStats();

            return GeneratedFileDTO.builder()
                    .fileContent(baos.toByteArray())
                    .fileName(fileName + "." + streamWriter.getExtension().getValue())
                    .fileStatus(FileStatusEnum.SUCCESS)
                    .fileType(this.getFileType())
                    .count(stats.getCount())
                    .sumAmount(stats.getSum())
                    .build();

        } catch (Exception e) {
            log.error("Export failed", e);

            return GeneratedFileDTO.builder()
                    .fileType(this.getFileType())
                    .fileStatus(FileStatusEnum.ERROR)
                    .build();
        }
    }

    @Override
    public Function<PaymentQueryBankFileDTO, MellatBankControlNonIranianDTO> getMapper() {
        return mellatMapper::mapNonIranian;
    }

    @Override
    public String getFileName() {
        return "mellat_non_iranian_control_" + System.currentTimeMillis();
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.MELLAT;
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.CONTROL_NON_IRANIAN_FILE;
    }

}
