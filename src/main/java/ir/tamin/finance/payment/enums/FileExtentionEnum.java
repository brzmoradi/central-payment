package ir.tamin.finance.payment.enums;

import lombok.Getter;

@Getter
public enum FileExtentionEnum {
    CSV("csv"),
    EXEL("xlsx"),
    XLS("xls"),
    TEXT("txt"),
    DAT("dat"),
    PAY("pay");

    private final String value;

    FileExtentionEnum(String value) {
        this.value = value;
    }
}
