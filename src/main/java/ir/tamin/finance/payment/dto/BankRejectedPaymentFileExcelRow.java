package ir.tamin.finance.payment.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class BankRejectedPaymentFileExcelRow {

    @ExcelProperty(value = {"کد ملی"}, index = 0)
    private String nationalCode;

    @ExcelProperty(value = {"شماره حساب"}, index = 1)
    private String accountNumber;
}
