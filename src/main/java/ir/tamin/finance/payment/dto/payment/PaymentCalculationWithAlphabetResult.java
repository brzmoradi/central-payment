package ir.tamin.finance.payment.dto.payment;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PaymentCalculationWithAlphabetResult extends PaymentCalculationResult {
    private final String alphabetLetter;

    public PaymentCalculationWithAlphabetResult(Long count, Long sum, String bankName, String name, String alphabetLetter) {
        super(count, sum, bankName, name);
        this.alphabetLetter = alphabetLetter;
    }
}


