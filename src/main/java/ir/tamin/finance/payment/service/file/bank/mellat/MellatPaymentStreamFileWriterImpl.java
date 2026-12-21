package ir.tamin.finance.payment.service.file.bank.mellat;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.mellat.MellatPaymentDTO;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentGroupForPaymentFileResult;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileExtentionEnum;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.mellat.MellatBankFileProcessorMapper;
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
public class MellatPaymentStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, MellatPaymentDTO> {

    private final MellatBankFileProcessorMapper mellatBankFileProcessorMapper;

    @Override
    public GeneratedFileDTO write(Iterator<MellatPaymentDTO> iterator, String summaryLine) throws IOException {

        FixedWidthFileStreamWriter<MellatPaymentDTO> writer =
                new FixedWidthFileStreamWriter<>(
                        buildFields(),
                        MellatPaymentDTO::getAmount,
                        StandardCharsets.UTF_8,
                        summaryLine,
                        null,
                        FileExtentionEnum.PAY
                );

        StreamingExportPipeline<MellatPaymentDTO> pipeline =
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
    public Function<PaymentQueryBankFileDTO, MellatPaymentDTO> getMapper() {
        return mellatBankFileProcessorMapper::toPayment;
    }

    @Override
    public String getFileName() {
        return "mellat_payment_" + System.currentTimeMillis();
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.MELLAT;
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.PAYMENT_FILE;
    }


    private List<FixedWidthField<MellatPaymentDTO>> buildFields() {
        AtomicLong rowCounter = new AtomicLong(1);
        return List.of(
                new FixedWidthField<>(MellatPaymentDTO::getAccountNumber, 10, '0', true),
                new FixedWidthField<>(MellatPaymentDTO::getAmount, 15, '0', true),
                new FixedWidthField<>(dto -> "", 17, '0', true),
                new FixedWidthField<>(dto -> "", 10, ' ', true),
                new FixedWidthField<>(dto -> rowCounter.getAndIncrement(), 6, '0', false)
        );
    }

    @Override
    public String generateSummaryLine(CalculatePaymentGroupForPaymentFileResult calculatePaymentGroupForPaymentFileResult) {
        return new StringBuilder("0009431")
                .append(new FixedWidthField<>(CalculatePaymentGroupForPaymentFileResult::getCount, 6, '0', true).format(calculatePaymentGroupForPaymentFileResult))
                .append(new FixedWidthField<>(CalculatePaymentGroupForPaymentFileResult::getSumAmount, 10, '0', true).format(calculatePaymentGroupForPaymentFileResult))
                .append("815")
                .append("00000000000000108")
                .toString();

    }
}
