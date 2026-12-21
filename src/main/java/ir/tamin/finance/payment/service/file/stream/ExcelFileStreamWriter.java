package ir.tamin.finance.payment.service.file.stream;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import ir.tamin.finance.payment.configuration.exel.RtlSheetHandler;
import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.enums.FileExtentionEnum;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;


public class ExcelFileStreamWriter<T> implements FileStreamWriter<T> {

    private final String sheetName;
    private final Class<T> modelClass;
    private final int batchSize;
    private final Function<T, Long> amountExtractor;

    private final StreamStats stats = new StreamStats();

    public ExcelFileStreamWriter(String sheetName, Class<T> modelClass, int batchSize, Function<T, Long> amountExtractor) {
        this.sheetName = sheetName;
        this.modelClass = modelClass;
        this.batchSize = batchSize;
        this.amountExtractor = amountExtractor;
    }

    @Override
    public void write(OutputStream os, Iterator<T> iterator) throws IOException {
        ExcelWriter writer = EasyExcel.write(os, modelClass)
                .autoCloseStream(false)
                .registerWriteHandler(new RtlSheetHandler())
                .build();
        try {
            WriteSheet sheet = EasyExcel.writerSheet(sheetName).build();
            List<T> buffer = new ArrayList<>(batchSize);

            while (iterator.hasNext()) {
                T item = iterator.next();
                Long amount = amountExtractor.apply(item);
                stats.add(amount);
                buffer.add(item);

                if (buffer.size() == batchSize) {
                    writer.write(buffer, sheet);
                    buffer.clear();
                }
            }

            if (!buffer.isEmpty()) {
                writer.write(buffer, sheet);
            }

        } finally {
            writer.finish();
        }
    }

    @Override
    public StreamStats getStats() {
        return stats;
    }

    @Override
    public FileExtentionEnum getExtension() {
        return FileExtentionEnum.EXEL;
    }
}
