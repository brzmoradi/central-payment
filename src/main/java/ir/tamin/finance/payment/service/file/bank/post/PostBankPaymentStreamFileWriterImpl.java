package ir.tamin.finance.payment.service.file.bank.post;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.post.PostBankPaymentDTO;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.post.PostBankFileProcessorMapper;
import ir.tamin.finance.payment.service.file.BankFileStreamGenerator;
import ir.tamin.finance.payment.service.file.stream.ExcelFileStreamWriter;
import ir.tamin.finance.payment.service.file.stream.StreamingExportPipeline;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
@Slf4j
public class PostBankPaymentStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, PostBankPaymentDTO> {

    private final PostBankFileProcessorMapper postBankFileProcessorMapper;

    @Override
    public GeneratedFileDTO write(Iterator<PostBankPaymentDTO> iterator,String summaryLine) throws IOException {
        ExcelFileStreamWriter<PostBankPaymentDTO> writer =
                new ExcelFileStreamWriter<>(
                        "sheet1",
                        PostBankPaymentDTO.class,
                        5000,
                        PostBankPaymentDTO::getAmount
                );

        StreamingExportPipeline<PostBankPaymentDTO> pipeline =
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
    public Function<PaymentQueryBankFileDTO, PostBankPaymentDTO> getMapper() {
        return postBankFileProcessorMapper::mapPayment;
    }

    @Override
    public String getFileName() {
        return "post_bank_payment_" + System.currentTimeMillis();
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.PAYMENT_FILE;
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.POST_BANK;
    }


}
