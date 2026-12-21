package ir.tamin.finance.payment.util;

import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.OutputStream;

/**
 * An OutputStream wrapper that ignores close() calls.
 * Prevents BufferedOutputStream/Writer from closing the underlying stream.
 */
@Slf4j
public class NonClosingOutputStream extends OutputStream {

    private final OutputStream delegate;

    public NonClosingOutputStream(OutputStream delegate) {
        this.delegate = delegate;
    }

    @Override
    public void write(int b) throws IOException {
        delegate.write(b);
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        delegate.write(b, off, len);
    }

    @Override
    public void flush() throws IOException {
        delegate.flush();
    }

    @Override
    public void close() {
        //  Do NOT close the delegate - just flush to ensure data is written
        try {
            delegate.flush();
        } catch (IOException e) {
            log.error("Failed to flush delegate OutputStream", e);
            // Log but don't throw - we're intentionally not closing
        }
    }
}