package ir.tamin.finance.payment.service.file.stream;

import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.enums.FileExtentionEnum;
import ir.tamin.finance.payment.util.NonClosingOutputStream;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

public class FixedWidthFileStreamWriter<T> implements FileStreamWriter<T> {

    private final List<FixedWidthField<T>> fields;
    private final Function<T, Long> amountExtractor;
    private final StreamStats stats = new StreamStats();
    private final Charset charset;
    private final String lineSeparator = System.lineSeparator();
    private final String trailerLine;
    private final FileExtentionEnum fileExtentionEnum;
    private final String headerLine;

    public FixedWidthFileStreamWriter(List<FixedWidthField<T>> fields,
                                      Function<T, Long> amountExtractor,
                                      Charset charset,
                                      String headerLine,
                                      String trailerLine,
                                      FileExtentionEnum fileExtentionEnum) {
        this.fields = fields;
        this.amountExtractor = amountExtractor;
        this.charset = charset != null ? charset : StandardCharsets.UTF_8;
        this.trailerLine = trailerLine;
        this.fileExtentionEnum = fileExtentionEnum;
        this.headerLine = headerLine;
    }


    @Override
    public void write(OutputStream os, Iterator<T> iterator) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new NonClosingOutputStream(os), charset))) {

            if (headerLine != null && !headerLine.isEmpty()) {
                writer.write(headerLine);
                writer.write(lineSeparator);
            }

            while (iterator.hasNext()) {
                T item = iterator.next();
                stats.add(amountExtractor.apply(item));
                writer.write(formatRecord(item));
                writer.write(lineSeparator);
            }

            if (trailerLine != null) {
                writer.write(trailerLine);
                writer.write(lineSeparator);
            }

            writer.flush();
        }
    }

    private String formatRecord(T item) {
        StringBuilder sb = new StringBuilder();
        for (FixedWidthField<T> field : fields) {
            sb.append(field.format(item));
        }
        return sb.toString();
    }

    @Override
    public FileExtentionEnum getExtension() {
        return this.fileExtentionEnum;
    }

    @Override
    public StreamStats getStats() {
        return stats;
    }
}