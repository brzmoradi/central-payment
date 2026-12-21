package ir.tamin.finance.payment.service.file.stream;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SequenceWriter;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.enums.FileExtentionEnum;
import lombok.Getter;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.function.Function;

@Getter
public class CsvFileStreamWriter<T> implements FileStreamWriter<T> {

    private static final CsvMapper CSV_MAPPER = new CsvMapper();

    static {
        CSV_MAPPER.configure(JsonGenerator.Feature.AUTO_CLOSE_TARGET, false);
        CSV_MAPPER.registerModule(new JavaTimeModule());
        CSV_MAPPER.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    private final Function<T, Long> amountExtractor;

    private final CsvSchema schema;
    private final boolean includeBom;


    private final StreamStats stats = new StreamStats();

    @Override
    public StreamStats getStats() {
        return stats;
    }

    public CsvFileStreamWriter(Class<T> modelClass, boolean includeBom, Function<T, Long> amountExtractor) {
        this.schema = CSV_MAPPER.schemaFor(modelClass)
                .withHeader()
                .withColumnSeparator(',')
                .withQuoteChar('"');
        this.includeBom = includeBom;
        this.amountExtractor = amountExtractor;
    }


    public CsvFileStreamWriter(Class<T> modelClass, char separator, boolean includeBom, Function<T, Long> amountExtractor) {
        this.schema = CSV_MAPPER.schemaFor(modelClass)
                .withHeader()
                .withColumnSeparator(separator)
                .withQuoteChar('"');
        this.includeBom = includeBom;
        this.amountExtractor = amountExtractor;
    }


    public CsvFileStreamWriter(Class<T> modelClass, char separator, char quoteChar, boolean includeBom, Function<T, Long> amountExtractor) {
        this.schema = CSV_MAPPER.schemaFor(modelClass)
                .withHeader()
                .withColumnSeparator(separator)
                .withQuoteChar(quoteChar);
        this.includeBom = includeBom;
        this.amountExtractor = amountExtractor;
    }


    @Override
    public void write(OutputStream os, Iterator<T> iterator) throws IOException {
        if (includeBom) {
            os.write(0xEF);
            os.write(0xBB);
            os.write(0xBF);
        }
        try (SequenceWriter seqWriter = CSV_MAPPER.writer(schema).writeValues(os)) {
            while (iterator.hasNext()) {
                T item = iterator.next();
                stats.add(amountExtractor.apply(item));
                seqWriter.write(item);
            }
        }
    }

    @Override
    public FileExtentionEnum getExtension() {
        return FileExtentionEnum.CSV;
    }
}
