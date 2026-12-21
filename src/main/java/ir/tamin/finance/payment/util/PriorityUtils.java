package ir.tamin.finance.payment.util;

import ir.tamin.finance.payment.exception.BadRequestException;

public class PriorityUtils {
    private PriorityUtils() {
    }

    public static Integer checkPriorityValue(Integer priority) {
        if (priority == null) {
            return null;
        }
        if (priority < 0 || priority > 100) {
            throw new BadRequestException("priority.not.valid");
        }
        return priority;
    }

}
