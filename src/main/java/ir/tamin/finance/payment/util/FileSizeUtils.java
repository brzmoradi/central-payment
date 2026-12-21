package ir.tamin.finance.payment.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class FileSizeUtils {


    public static long bytesToKilobytes(long bytes) {
        return bytes / 1024;
    }

    public static double bytesToKilobytesAsDecimal(long bytes) {
        return Math.round((bytes / 1024.0) * 100.0) / 100.0;
    }
}
