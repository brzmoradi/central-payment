package ir.tamin.finance.payment.dto.file.bank.post;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class PostBankControlIranianDTO {

    @ExcelProperty("کد ملی")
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
