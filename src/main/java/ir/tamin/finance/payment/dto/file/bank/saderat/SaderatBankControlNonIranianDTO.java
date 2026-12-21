package ir.tamin.finance.payment.dto.file.bank.saderat;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class SaderatBankControlNonIranianDTO {

    @ExcelProperty("کد اتباع خارجی")
    private String nationalCode;
    @ExcelProperty("شماره حساب")
    private String accountNumber;
    @ExcelProperty("مبلغ")
    private Long amount;

}
