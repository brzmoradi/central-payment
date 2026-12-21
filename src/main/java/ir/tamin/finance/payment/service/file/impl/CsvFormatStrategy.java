package ir.tamin.finance.payment.service.file.impl;

import ir.tamin.finance.payment.enums.FileExtentionEnum;
import ir.tamin.finance.payment.service.file.FileFormatStrategy;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.function.Function;

public class CsvFormatStrategy<T> implements FileFormatStrategy<T> {

    private BufferedWriter writer;
    private final String[] headers;
    private final Function<T, String[]> rowMapper;
    private boolean isFirstRow = true;

    public CsvFormatStrategy(String[] headers, Function<T, String[]> rowMapper) {
        this.headers = headers;
        this.rowMapper = rowMapper;
    }

    @Override
    public void init(OutputStream os) throws IOException {
        os.write(0xEF); os.write(0xBB); os.write(0xBF);
        writer = new BufferedWriter(new OutputStreamWriter(os, StandardCharsets.UTF_8));
        writer.write(String.join(",", headers));
        writer.newLine();
    }

    @Override
    public void writeChunk(OutputStream os, List<T> data) throws IOException {
        for (T item : data) {
            String[] fields = rowMapper.apply(item);
            for (int i = 0; i < fields.length; i++) {
                writer.write(escapeCsv(fields[i]));
                if (i < fields.length - 1) writer.write(',');
            }
            writer.newLine();
        }
        writer.flush();
    }

    @Override
    public void finish(OutputStream os) throws IOException {
        writer.flush();
    }

    @Override
    public FileExtentionEnum getExtension() {
        return FileExtentionEnum.CSV;
    }


    private String escapeCsv(String value) {
        if (value == null) return "";
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
