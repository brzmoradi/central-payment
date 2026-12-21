package ir.tamin.finance.payment.dto.file.bank.sepah;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class SepahBankControlNonIranianDTO {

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
