package ir.tamin.finance.payment.service.file;

import ir.tamin.finance.payment.enums.FileExtentionEnum;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

public interface FileFormatStrategy<T> {

    void init(OutputStream os) throws IOException;

    void writeChunk(OutputStream os, List<T> data) throws IOException;

    void finish(OutputStream os) throws IOException;

    FileExtentionEnum getExtension();

}
