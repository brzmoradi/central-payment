package ir.tamin.finance.payment.service.file.stream;

import ir.tamin.finance.payment.dto.file.StreamStats;
import ir.tamin.finance.payment.enums.FileExtentionEnum;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;

public interface FileStreamWriter<T> {

    void write(OutputStream os, Iterator<T> iterator) throws IOException;

    FileExtentionEnum getExtension();

    StreamStats getStats();
}
