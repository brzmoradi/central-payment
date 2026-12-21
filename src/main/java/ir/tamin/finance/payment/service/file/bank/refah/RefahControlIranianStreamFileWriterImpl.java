package ir.tamin.finance.payment.service.file.bank.refah;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.refah.RefahBankControlIranianDTO;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.RefahControlIranianFileMapper;
import ir.tamin.finance.payment.service.file.BankFileStreamGenerator;
import ir.tamin.finance.payment.service.file.stream.CsvFileStreamWriter;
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
public class RefahControlIranianStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, RefahBankControlIranianDTO> {

    private final RefahControlIranianFileMapper refahControlIranianFileMapper;

    @Override
    public GeneratedFileDTO write(Iterator<RefahBankControlIranianDTO> iterator,String summaryLine) throws IOException {

        CsvFileStreamWriter<RefahBankControlIranianDTO> streamWriter =
                new CsvFileStreamWriter<>(
                        RefahBankControlIranianDTO.class,
                        ';',
                        true,
                        RefahBankControlIranianDTO::getAmount
                );

        StreamingExportPipeline<RefahBankControlIranianDTO> pipeline = new StreamingExportPipeline<>(streamWriter, true);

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
                    .sumAmount(stats.getSum())
                    .count(stats.getCount())
                    .build();

        } catch (IOException e) {
            log.error(e.getMessage(), e);
            return GeneratedFileDTO.builder()
                    .fileType(this.getFileType()).fileStatus(FileStatusEnum.ERROR).build();
        }
    }

    @Override
    public Function<PaymentQueryBankFileDTO, RefahBankControlIranianDTO> getMapper() {
        return refahControlIranianFileMapper::map;
    }

    @Override
    public String getFileName() {
        return "refah_iranian_control_" + System.currentTimeMillis();
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.CONTROL_IRANIAN_FILE;
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.REFAH;
    }
}
