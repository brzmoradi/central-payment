package ir.tamin.finance.payment.service.file.stream;

import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Slf4j
public class StreamingExportPipeline<T> {

    private final FileStreamWriter<T> fileStrategy;
    private final boolean compressGzip;


    public StreamingExportPipeline(FileStreamWriter<T> fileStrategy, boolean compressGzip) {
        this.fileStrategy = fileStrategy;
        this.compressGzip = compressGzip;
    }

    public StreamingExportPipeline(FileStreamWriter<T> fileStrategy) {
        this.fileStrategy = fileStrategy;
        this.compressGzip = false;
    }

    public void export(Iterator<T> iterator, OutputStream targetStream) throws IOException {
        OutputStream destination = targetStream;
        GZIPOutputStream gzipOut = null;

        try {
            if (compressGzip) {
                gzipOut = new GZIPOutputStream(targetStream);
                destination = gzipOut;
            }

            fileStrategy.write(destination, iterator);

            if (compressGzip && gzipOut != null) {
                gzipOut.finish();
            }
        } finally {
            if (gzipOut != null) {
                gzipOut.flush();
            }
        }
    }


    public void export(Iterator<T> iterator, OutputStream targetStream, String baseName) throws IOException {
        String safeBase = (baseName != null && !baseName.isBlank()) ? baseName : "export";
        String innerFileName = safeBase + "." + fileStrategy.getExtension().getValue();
        boolean entryOpened = false;
        ZipOutputStream zipOut = null;
        try {
            if (compressGzip) {
                zipOut = new ZipOutputStream(targetStream);
                zipOut.putNextEntry(new ZipEntry(innerFileName));
                entryOpened = true;
            }

            fileStrategy.write(compressGzip ? zipOut : targetStream, iterator);

            if (compressGzip && zipOut != null) {
                zipOut.closeEntry();
                zipOut.finish();
            }
        } finally {
            if (compressGzip && entryOpened && zipOut != null) {
                try {
                    zipOut.closeEntry();
                } catch (IOException e) {
                    log.warn("Failed to close ZIP entry", e);
                }
            }
        }
    }
}
