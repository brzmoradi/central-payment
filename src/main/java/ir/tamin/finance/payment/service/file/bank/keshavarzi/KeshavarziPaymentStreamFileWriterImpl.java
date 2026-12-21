package ir.tamin.finance.payment.service.file.bank.keshavarzi;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.keshavarzi.KeshavarziPaymentDTO;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentGroupForPaymentFileResult;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileExtentionEnum;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.keshavarzi.KeshavarziBankFileProcessorMapper;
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
public class KeshavarziPaymentStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, KeshavarziPaymentDTO> {

    private final KeshavarziBankFileProcessorMapper keshavarziMapper;

    @Override
    public GeneratedFileDTO write(Iterator<KeshavarziPaymentDTO> iterator, String summaryLine) throws IOException {

        FixedWidthFileStreamWriter<KeshavarziPaymentDTO> writer =
                new FixedWidthFileStreamWriter<>(
                        buildFields(),
                        KeshavarziPaymentDTO::getAmount,
                        StandardCharsets.UTF_8,
                        null,
                        summaryLine,
                        FileExtentionEnum.DAT
                );

        StreamingExportPipeline<KeshavarziPaymentDTO> pipeline =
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
    public Function<PaymentQueryBankFileDTO, KeshavarziPaymentDTO> getMapper() {
        return keshavarziMapper::toPayment;
    }

    @Override
    public String getFileName() {
        return "keshavarzi_payment_" + System.currentTimeMillis();
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.KESHAVARZI;
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.PAYMENT_FILE;
    }


    private List<FixedWidthField<KeshavarziPaymentDTO>> buildFields() {
        AtomicLong rowCounter = new AtomicLong(1);
        return List.of(
                new FixedWidthField<>(dto -> rowCounter.getAndIncrement(),
                        5,
                        '0',
                        true),
                new FixedWidthField<>(KeshavarziPaymentDTO::getAccountNumber, 13, '0', true),
                new FixedWidthField<>(KeshavarziPaymentDTO::getAmount, 15, '0', true),
                new FixedWidthField<>(dto -> "", 15, '0', true)
        );
    }

    @Override
    public String generateSummaryLine(CalculatePaymentGroupForPaymentFileResult calculatePaymentGroupForPaymentFileResult) {
        return new StringBuilder("T")
                .append(new FixedWidthField<>(a -> "", 5, '0', true).format(""))
                .append(new FixedWidthField<>(a -> "", 4, '0', true).format(""))
                .append(new FixedWidthField<>(a -> "", 10, '0', true).format(""))
                .append(new FixedWidthField<>(CalculatePaymentGroupForPaymentFileResult::getSumAmount, 10, '0', true)
                        .format(calculatePaymentGroupForPaymentFileResult))
                .toString();
    }
}
