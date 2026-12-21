package ir.tamin.finance.payment.service.file.stream;

import java.util.function.Function;

public class FixedWidthField<T> {
    private final Function<T, Object> extractor;
    private final int length;
    private final char padding;
    private final boolean rightAligned; // true = pad left (right align), false = pad right (left align)

    public FixedWidthField(Function<T, Object> extractor, int length, char padding, boolean rightAligned) {
        this.extractor = extractor;
        this.length = length;
        this.padding = padding;
        this.rightAligned = rightAligned;
    }

    public String format(T item) {
        Object value = extractor.apply(item);
        String str = value == null ? "" : value.toString();

        if (str.length() > length) {
            return rightAligned ? str.substring(str.length() - length) : str.substring(0, length);
        }

        StringBuilder sb = new StringBuilder(length);
        int padCount = length - str.length();
        if (rightAligned) {
            for (int i = 0; i < padCount; i++) sb.append(padding);
            sb.append(str);
        } else {
            sb.append(str);
            for (int i = 0; i < padCount; i++) sb.append(padding);
        }
        return sb.toString();
    }
}