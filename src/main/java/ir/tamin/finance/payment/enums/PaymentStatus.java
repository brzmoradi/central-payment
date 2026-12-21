package ir.tamin.finance.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RequiredArgsConstructor
@Getter
public enum PaymentStatus {

    INIT(1, Category.OPEN),
    GROUPED(2, Category.IN_PROGRESS),
    SENT_TO_SYSTEM(3, Category.IN_PROGRESS),
    SYSTEM_VERIFIED(4, Category.VERIFIED),
    BANK_REJECTED(5, Category.FAILED),
    SYSTEM_NOT_VERIFIED(6, Category.FAILED),
    ORIGIN_SYSTEM_REJECTED(7,Category.FAILED),
    PAID(8, Category.SUCCESS);

    private final Integer value;
    private final Category category;


    private final static Map<Integer, PaymentStatus> CACHE =
            Stream.of(PaymentStatus.values()).collect(Collectors.toMap(PaymentStatus::getValue, Function.identity()));

    public enum Category {
        OPEN,
        IN_PROGRESS,
        VERIFIED,
        SUCCESS,
        FAILED
    }

    private static final Map<Category, List<PaymentStatus>> CACHE_CATEGORY =
            Stream.of(values())
                    .collect(Collectors.groupingBy(
                            PaymentStatus::getCategory,
                            Collectors.collectingAndThen(
                                    Collectors.toList(),
                                    List::copyOf
                            )
                    ));

    public static List<PaymentStatus> fromCategory(Category category) {
        return CACHE_CATEGORY.getOrDefault(category, List.of());
    }

    public static PaymentStatus fromValue(Integer value) {
        PaymentStatus status = CACHE.get(value);
        if (status == null) {
            throw new IllegalArgumentException("Unknown PaymentStatus value: " + value);
        }
        return status;
    }
}
