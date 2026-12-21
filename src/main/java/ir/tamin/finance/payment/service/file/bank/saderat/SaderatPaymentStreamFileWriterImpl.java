package ir.tamin.finance.payment.service.file.bank.saderat;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.saderat.SaderatBankPaymentDTO;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileExtentionEnum;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.saderat.SaderatBankFileProcessorMapper;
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
public class SaderatPaymentStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, SaderatBankPaymentDTO> {

    private final SaderatBankFileProcessorMapper saderatBankFileProcessorMapper;

    @Override
    public GeneratedFileDTO write(Iterator<SaderatBankPaymentDTO> iterator, String summaryLine) throws IOException {
        FixedWidthFileStreamWriter<SaderatBankPaymentDTO> writer =
                new FixedWidthFileStreamWriter<>(
                        buildFields(),
                        SaderatBankPaymentDTO::getAmount,
                        StandardCharsets.UTF_8,
                        summaryLine,
                        null,
                        FileExtentionEnum.TEXT
                );

        StreamingExportPipeline<SaderatBankPaymentDTO> pipeline =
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
    public Function<PaymentQueryBankFileDTO, SaderatBankPaymentDTO> getMapper() {
        return saderatBankFileProcessorMapper::mapPayment;
    }

    @Override
    public String getFileName() {
        return "saderat_payment_" + System.currentTimeMillis();
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.SADERAT;
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.PAYMENT_FILE;
    }


    private List<FixedWidthField<SaderatBankPaymentDTO>> buildFields() {
        AtomicLong rowCounter = new AtomicLong(1);
        return List.of(
                new FixedWidthField<>(dto -> rowCounter.getAndIncrement(), 5, '0', true),
                new FixedWidthField<>(SaderatBankPaymentDTO::getAccountNumber, 13, '0', true),
                new FixedWidthField<>(SaderatBankPaymentDTO::getAmount, 15, '0', true),
                new FixedWidthField<>(dto -> "", 15, '0', true)
        );
    }
}
