package ir.tamin.finance.payment.service.file.bank.keshavarzi;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.keshavarzi.KeshavarziBankControlNonIranianDTO;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.keshavarzi.KeshavarziBankFileProcessorMapper;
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
public class KeshavarziControlNonIranianStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, KeshavarziBankControlNonIranianDTO> {

    private final KeshavarziBankFileProcessorMapper keshavarziMapper;

    @Override
    public GeneratedFileDTO write(Iterator<KeshavarziBankControlNonIranianDTO> iterator, String summaryLine) throws IOException {

        ExcelFileStreamWriter<KeshavarziBankControlNonIranianDTO> streamWriter =
                new ExcelFileStreamWriter<>(
                        "sheet1",
                        KeshavarziBankControlNonIranianDTO.class,
                        5000,
                        KeshavarziBankControlNonIranianDTO::getAmount
                );

        StreamingExportPipeline<KeshavarziBankControlNonIranianDTO> pipeline =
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
    public Function<PaymentQueryBankFileDTO, KeshavarziBankControlNonIranianDTO> getMapper() {
        return keshavarziMapper::mapNonIranian;
    }

    @Override
    public String getFileName() {
        return "keshavarzi_non_iranian_control_" + System.currentTimeMillis();
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.KESHAVARZI;
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.CONTROL_NON_IRANIAN_FILE;
    }

}
