package ir.tamin.finance.payment.util;

import ir.tamin.finance.payment.enums.AccountType;
import ir.tamin.finance.payment.exception.BadRequestException;
import org.apache.commons.lang3.StringUtils;

public class AccountTypeUtils {

    private AccountTypeUtils() {
    }

    public static AccountType detectAccountType(String accountNumber) {
        if (!StringUtils.isEmpty(accountNumber)) {
            if (accountNumber.matches("^IR\\d{24}$")) return AccountType.IBAN;
            if (accountNumber.matches("^\\d+$")) return AccountType.ACCOUNT_NUMBER;
        }
        throw new BadRequestException("invalid.payment.account.number");
    }

}
