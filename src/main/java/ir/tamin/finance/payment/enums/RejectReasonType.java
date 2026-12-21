package ir.tamin.finance.payment.enums;

import ir.tamin.finance.payment.exception.BadRequestException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum RejectReasonType {
    ACCOUNT_IS_BLOCK("01", "بسته بودن حساب"),
    MISMATCH_ACCOUNT_NATIONAL_CODE("02", "عدم تطابق کدملی و شماره حساب"),
    INVALID_BANK("03", "بانک نامعتبر"),
    NEED_MORE_REVIEW("04", "نیاز به بررسی بیشتر"),
    ELAM_SHOBE("05", "اعلامی شعبه"),
    INVALID_ACCOUNT("06", "شماره حساب نامعتبر"),
    INVALID_ACCOUNT_CODE("07", "کد حساب نامعتبر"),
    OTHERS("99", "دیگر"),
    ;

    private final String code;
    private final String persianTitle;

    public static Map<String, RejectReasonType> cacheName = Stream
            .of(RejectReasonType.values())
            .collect(java.util.stream.Collectors.toMap(RejectReasonType::name, Function.identity()));

    public static Map<String, RejectReasonType> cacheCode = Stream
            .of(RejectReasonType.values())
            .collect(java.util.stream.Collectors.toMap(RejectReasonType::getCode, Function.identity()));

    public static RejectReasonType get(String value) {
        RejectReasonType rejectReasonType = cacheCode.get(value);
        if (rejectReasonType == null) {
            throw new BadRequestException("rejected.reason.type.not.valid");
        }
        return rejectReasonType;
    }

    public static RejectReasonType getByName(String value) {
        RejectReasonType rejectReasonType = cacheName.get(value);
        if (rejectReasonType == null) {
            throw new BadRequestException("rejected.reason.type.not.valid");
        }
        return rejectReasonType;
    }

    public static RejectReasonType getOrDefault(String value) {
        return cacheCode.getOrDefault(value, OTHERS);
    }

}
