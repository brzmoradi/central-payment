package ir.tamin.finance.payment.service.file.impl;

import com.fasterxml.jackson.databind.SequenceWriter;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import ir.tamin.finance.payment.enums.FileExtentionEnum;
import ir.tamin.finance.payment.service.file.FileFormatStrategy;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

public class CsvFormatJacksonStrategy<T> implements FileFormatStrategy<T> {

    private static final CsvMapper CSV_MAPPER = new CsvMapper();

    static {
        CSV_MAPPER.configure(com.fasterxml.jackson.core.JsonGenerator.Feature.AUTO_CLOSE_TARGET, false);
    }

    private final CsvSchema schema;
    private SequenceWriter sequenceWriter;


    public CsvFormatJacksonStrategy(Class<T> modelClass) {
        this.schema = CSV_MAPPER.schemaFor(modelClass)
                .withHeader()
                .withColumnSeparator(',')
                .withQuoteChar('"');
    }

    public CsvFormatJacksonStrategy(Class<T> modelClass, char columnSeparator) {
        this.schema = CSV_MAPPER.schemaFor(modelClass)
                .withHeader()
                .withColumnSeparator(columnSeparator)
                .withQuoteChar('"');
    }

    public CsvFormatJacksonStrategy(List<String> headers) {
        CsvSchema.Builder builder = CsvSchema.builder();
        headers.forEach(builder::addColumn);
        this.schema = builder.setUseHeader(true)
                .setColumnSeparator(',')
                .setQuoteChar('"')
                .build();
    }

    @Override
    public void init(OutputStream os) throws IOException {
        os.write(0xEF);
        os.write(0xBB);
        os.write(0xBF);
        sequenceWriter = CSV_MAPPER.writer(schema).writeValues(os);

    }

    @Override
    public void writeChunk(OutputStream os, List<T> data) throws IOException {
        sequenceWriter.writeAll(data);
    }

    @Override
    public void finish(OutputStream os) throws IOException {
        sequenceWriter.flush();
        sequenceWriter.close();
    }

    @Override
    public FileExtentionEnum getExtension() {
        return FileExtentionEnum.CSV;
    }
}
