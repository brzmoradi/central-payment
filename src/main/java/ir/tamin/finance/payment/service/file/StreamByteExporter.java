package ir.tamin.finance.payment.service.file;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.Deflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class StreamByteExporter<T> {
    private final FileFormatStrategy<T> formatStrategy;
    private final int batchSize;
    private final boolean compressZip;

    public StreamByteExporter(FileFormatStrategy<T> formatStrategy, int batchSize, boolean compressZip) {
        this.formatStrategy = formatStrategy;
        this.batchSize = batchSize;
        this.compressZip = compressZip;
    }

    public byte[] export(java.util.stream.Stream<T> stream, String baseFileName) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            OutputStream finalOut = baos;
            ZipOutputStream zos = null;

            if (compressZip) {
                zos = new ZipOutputStream(baos);
                zos.setLevel(Deflater.BEST_COMPRESSION);
                String zipEntryName = baseFileName + "." + formatStrategy.getExtension();
                zos.putNextEntry(new ZipEntry(zipEntryName));
                finalOut = zos;
            }

            formatStrategy.init(finalOut);
            Iterator<T> iterator = stream.iterator();
            List<T> buffer = new ArrayList<>(batchSize);

            while (iterator.hasNext()) {
                buffer.add(iterator.next());
                if (buffer.size() == batchSize) {
                    formatStrategy.writeChunk(finalOut, buffer);
                    buffer.clear();
                }
            }
            if (!buffer.isEmpty()) {
                formatStrategy.writeChunk(finalOut, buffer);
            }

            formatStrategy.finish(finalOut);

            if (compressZip && zos != null) {
//                zos.closeEntry();
                zos.finish();
            }
            return baos.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("خطا در تولید خروجی بایت", e);
        }
    }
}
