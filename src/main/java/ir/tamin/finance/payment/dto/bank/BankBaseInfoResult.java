package ir.tamin.finance.payment.dto.bank;

import lombok.Data;

@Data
public class BankBaseInfoResult {
    private String bankCode;
    private String bankName;
    private Integer status;
}
