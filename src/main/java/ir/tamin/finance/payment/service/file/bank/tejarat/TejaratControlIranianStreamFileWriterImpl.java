package ir.tamin.finance.payment.service.file.bank.tejarat;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.dto.file.bank.tejarat.TejaratBankIranianControlDTO;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileExtentionEnum;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.mapper.file.tejarat.TejaratBankFileProcessorMapper;
import ir.tamin.finance.payment.service.file.BankFileStreamGenerator;
import ir.tamin.finance.payment.service.file.stream.FixedWidthField;
import ir.tamin.finance.payment.service.file.stream.FixedWidthFileStreamWriter;
import ir.tamin.finance.payment.service.file.stream.StreamingExportPipeline;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;


@Service
@RequiredArgsConstructor
@Slf4j
public class TejaratControlIranianStreamFileWriterImpl implements BankFileStreamGenerator<PaymentQueryBankFileDTO, TejaratBankIranianControlDTO> {

    private final TejaratBankFileProcessorMapper tejaratBankFileProcessorMapper;

    @Override
    public GeneratedFileDTO write(Iterator<TejaratBankIranianControlDTO> iterator,String summaryLine) throws IOException {

        FixedWidthFileStreamWriter<TejaratBankIranianControlDTO> writer =
                new FixedWidthFileStreamWriter<>(
                        buildFields(),
                        TejaratBankIranianControlDTO::getAmount,
                        StandardCharsets.UTF_8,
                        summaryLine,
                        null,
                        FileExtentionEnum.DAT
                );

        StreamingExportPipeline<TejaratBankIranianControlDTO> pipeline =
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
    public Function<PaymentQueryBankFileDTO, TejaratBankIranianControlDTO> getMapper() {
        return tejaratBankFileProcessorMapper::mapIranian;
    }

    @Override
    public String getFileName() {
        return "tejarat_iranian_control_" + System.currentTimeMillis();
    }

    @Override
    public BankFileHandleType getBank() {
        return BankFileHandleType.TEJARAT;
    }

    @Override
    public FileTypeEnum getFileType() {
        return FileTypeEnum.CONTROL_IRANIAN_FILE;
    }


    private List<FixedWidthField<TejaratBankIranianControlDTO>> buildFields() {
        return List.of(
                new FixedWidthField<>(TejaratBankIranianControlDTO::getNationalCode, 10, '0', true),
                new FixedWidthField<>(TejaratBankIranianControlDTO::getAccountNumber, 15, '0', true),
                new FixedWidthField<>(TejaratBankIranianControlDTO::getAmount, 20, '0', true)
        );
    }
}
