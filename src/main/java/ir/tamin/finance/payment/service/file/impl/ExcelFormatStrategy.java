package ir.tamin.finance.payment.service.file.impl;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import ir.tamin.finance.payment.enums.FileExtentionEnum;
import ir.tamin.finance.payment.service.file.FileFormatStrategy;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

public class ExcelFormatStrategy<T> implements FileFormatStrategy<T> {
    private ExcelWriter writer;
    private WriteSheet sheet;
    private final Class<T> modelClass;
    private final String sheetName;


    public ExcelFormatStrategy(Class<T> modelClass, String sheetName) {
        this.modelClass = modelClass;
        this.sheetName = sheetName;
    }

    @Override
    public void init(OutputStream os) throws IOException {
        writer = EasyExcel.write(os, modelClass).build();
        sheet = EasyExcel.writerSheet(sheetName).build();
    }

    @Override
    public void writeChunk(OutputStream os, List<T> data) throws IOException {
        writer.write(data, sheet);
    }

    @Override
    public void finish(OutputStream os) throws IOException {
        writer.finish();
    }

    @Override
    public FileExtentionEnum getExtension() {
        return FileExtentionEnum.EXEL;
    }
}
