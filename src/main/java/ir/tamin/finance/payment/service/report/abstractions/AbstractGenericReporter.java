package ir.tamin.finance.payment.service.report.abstractions;

import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.service.file.stream.CsvFileStreamWriter;
import ir.tamin.finance.payment.service.file.stream.FileStreamWriter;
import ir.tamin.finance.payment.service.file.stream.StreamingExportPipeline;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.function.Function;

@Slf4j
public abstract class AbstractGenericReporter<E extends PaymentEntity, D>
        implements GenericReporter<E, D> {


    @Override
    public byte[] generateCsv(Iterator<D> iterator, String fileName, Function<D, Long> amountExtractor) {

        FileStreamWriter<D> streamWriter = new CsvFileStreamWriter<>(
                getTargetClass(),
                ';',
                true,
                amountExtractor
        );

        StreamingExportPipeline<D> pipeline = new StreamingExportPipeline<>(streamWriter, true);

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            pipeline.export(iterator, baos, fileName);
            baos.flush();
            return baos.toByteArray();
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            throw new BadRequestException("system.have.issue.in.generating.file");
        }
    }


    @Override
    public byte[] generateCsv(Iterator<D> iterator, String fileName, char separator, Function<D, Long> amountExtractor) {

        FileStreamWriter<D> streamWriter = new CsvFileStreamWriter<>(
                getTargetClass(),
                separator,
                true,
                amountExtractor
        );

        StreamingExportPipeline<D> pipeline = new StreamingExportPipeline<>(streamWriter, true);

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            pipeline.export(iterator, baos, fileName);
            baos.flush();
            return baos.toByteArray();
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            throw new BadRequestException("system.have.issue.in.generating.file");
        }
    }

}
