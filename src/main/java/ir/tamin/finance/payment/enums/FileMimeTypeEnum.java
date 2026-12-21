package ir.tamin.finance.payment.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum FileMimeTypeEnum {
    CSV("text/csv"),
    EXEL("application/vnd.ms-excel"),
    ZIP("application/zip");

    private final String value;
}
