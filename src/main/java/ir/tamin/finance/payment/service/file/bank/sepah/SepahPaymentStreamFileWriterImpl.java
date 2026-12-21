package ir.tamin.finance.payment.service.file.bank.sepah;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.sepah.SepahBankPaymentDTO;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentGroupForPaymentFileResult;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileExtentionEnum;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.sepah.SepahBankFileProcessorMapper;
import ir.tamin.finance.payment.service.file.BankFileStreamGenerator;
import ir.tamin.finance.payment.service.file.stream.FixedWidthField;
import ir.tamin.finance.payment.service.file.stream.FixedWidthFileStreamWriter;
import ir.tamin.finance.payment.service.file.stream.StreamingExportPipeline;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
@Slf4j
public class SepahPaymentStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, SepahBankPaymentDTO> {

    private final SepahBankFileProcessorMapper sepahBankFileProcessorMapper;

    @Override
    public GeneratedFileDTO write(Iterator<SepahBankPaymentDTO> iterator,String summaryLine) throws IOException {
        FixedWidthFileStreamWriter<SepahBankPaymentDTO> writer =
                new FixedWidthFileStreamWriter<>(
                        buildFields(),
                        SepahBankPaymentDTO::getAmount,
                        StandardCharsets.UTF_8,
                        summaryLine,
                        null,
                        FileExtentionEnum.PAY
                );

        StreamingExportPipeline<SepahBankPaymentDTO> pipeline =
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
    public Function<PaymentQueryBankFileDTO, SepahBankPaymentDTO> getMapper() {
        return sepahBankFileProcessorMapper::toPayment;
    }

    @Override
    public String getFileName() {
        return "sepah_bank_payment_" + System.currentTimeMillis();
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.PAYMENT_FILE;
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.SEPAH;
    }

    private List<FixedWidthField<SepahBankPaymentDTO>> buildFields() {
        return List.of(
                new FixedWidthField<>(SepahBankPaymentDTO::getNationalCode, 10, '0', true),
                new FixedWidthField<>(SepahBankPaymentDTO::getAccountNumber, 16, '0', true),
                new FixedWidthField<>(SepahBankPaymentDTO::getAmount, 15, '0', true)
        );
    }


    @Override
    public String generateSummaryLine(CalculatePaymentGroupForPaymentFileResult calculatePaymentGroupForPaymentFileResult) {

        String accountNo = "436800071304";

        return new StringBuilder("1")
                .append(",")
                .append(calculatePaymentGroupForPaymentFileResult.getCount())
                .append(",")
                .append(calculatePaymentGroupForPaymentFileResult.getSumAmount())
                .append(",")
                .append("لیست پرداخت")
                .append(",")
                .append("POSA")
                .append(System.lineSeparator())
                .append(accountNo)
                .append(",")
                .append(calculatePaymentGroupForPaymentFileResult.getSumAmount())
                .append(",")
                .append("D").toString();
    }
}
