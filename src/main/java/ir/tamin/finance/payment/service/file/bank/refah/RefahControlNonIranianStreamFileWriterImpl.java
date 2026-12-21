package ir.tamin.finance.payment.service.file.bank.refah;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.refah.RefahBankControlNonIranianDTO;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.RefahBankControlNonIranianFileMapper;
import ir.tamin.finance.payment.service.file.BankFileStreamGenerator;
import ir.tamin.finance.payment.service.file.stream.ExcelFileStreamWriter;
import ir.tamin.finance.payment.service.file.stream.StreamingExportPipeline;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
@Slf4j
public class RefahControlNonIranianStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, RefahBankControlNonIranianDTO> {

    private final RefahBankControlNonIranianFileMapper mapper;

    @Transactional(readOnly = true)
    @Override
    public GeneratedFileDTO write(Iterator<RefahBankControlNonIranianDTO> iterator,String summaryLine) throws IOException {

        ExcelFileStreamWriter<RefahBankControlNonIranianDTO> streamWriter =
                new ExcelFileStreamWriter<>(
                        "sheet1",
                        RefahBankControlNonIranianDTO.class,
                        5000,
                        RefahBankControlNonIranianDTO::getAmount
                );

        StreamingExportPipeline<RefahBankControlNonIranianDTO> pipeline =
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
    public Function<PaymentQueryBankFileDTO, RefahBankControlNonIranianDTO> getMapper() {
        return mapper::map;
    }

    @Override
    public String getFileName() {
        return "refah_non_iranian_control_" + System.currentTimeMillis();
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.REFAH;
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.CONTROL_NON_IRANIAN_FILE;
    }
}
