package ir.tamin.finance.payment.service.file.bank.tejarat;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.tejarat.TejaratBankControlNonIranianDTO;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.tejarat.TejaratBankFileProcessorMapper;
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
public class TejaratControlNonIranianStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, TejaratBankControlNonIranianDTO> {

    private final TejaratBankFileProcessorMapper tejaratBankFileProcessorMapper;

    @Override
    public GeneratedFileDTO write(Iterator<TejaratBankControlNonIranianDTO> iterator, String summaryLine) throws IOException {

        ExcelFileStreamWriter<TejaratBankControlNonIranianDTO> streamWriter =
                new ExcelFileStreamWriter<>(
                        "sheet1",
                        TejaratBankControlNonIranianDTO.class,
                        5000,
                        TejaratBankControlNonIranianDTO::getAmount
                );

        StreamingExportPipeline<TejaratBankControlNonIranianDTO> pipeline =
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
                    .count(stats.getCount())      // 🔥 FIX
                    .sumAmount(stats.getSum())      // 🔥 FIX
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
    public Function<PaymentQueryBankFileDTO, TejaratBankControlNonIranianDTO> getMapper() {
        return tejaratBankFileProcessorMapper::mapNonIranian;
    }

    @Override
    public String getFileName() {
        return "tejarat_non_iranian_control_" + System.currentTimeMillis();
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.TEJARAT;
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.CONTROL_NON_IRANIAN_FILE;
    }

}
