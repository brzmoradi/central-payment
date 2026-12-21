package ir.tamin.finance.payment.dto.file.bank.post;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class PostBankControlNonIranianDTO {

    @ExcelProperty("کد اتباع خارجی")
    private String nationalCode;
    @ExcelProperty("شماره حساب")
    private String accountNumber;
    @ExcelProperty("نام")
    private String firstName;
    @ExcelProperty("نام خانوادگی")
    private String lastName;
    @ExcelProperty("مبلغ")
    private Long amount;

}
