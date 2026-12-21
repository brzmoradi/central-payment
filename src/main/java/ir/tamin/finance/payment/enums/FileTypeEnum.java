package ir.tamin.finance.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum FileTypeEnum {
    PAYMENT_FILE(Type.PAYMENT),
    CONTROL_IRANIAN_FILE(Type.CONTROL),
    CONTROL_NON_IRANIAN_FILE(Type.CONTROL);

    private final Type type;

    public enum Type {
        CONTROL,
        PAYMENT
    }
}
