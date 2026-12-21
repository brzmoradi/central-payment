package ir.tamin.finance.payment.dto.bank;

import ir.tamin.finance.payment.dto.AccountNationalCodePair;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BankRejectedPensionPaymentDTO {
    private Long effectivePersianDate;
    private Integer periodPersianMonthDate;
    private Integer subSystemTypeId;
    private List<AccountNationalCodePair> accountNationalCodePairs;
}
