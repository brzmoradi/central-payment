package ir.tamin.finance.payment.dto.file.exel;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class BankRejectedCustomerClubPaymentToExelReportDTO {

    @ExcelProperty("نام")
    private String firstName;
    @ExcelProperty("نام خانوادگی")
    private String lastName;
    @ExcelProperty("کدملی")
    private String nationalCode;
    @ExcelProperty("شماره حساب")
    private String accountNumber;
    @ExcelProperty("مبلغ")
    private Long amount;
    @ExcelProperty("نام بانک")
    private String bankName;
    @ExcelProperty("شماره بیمه")
    private String insuranceNumber;
    @ExcelProperty("ملیت")
    private String nationality;
    @ExcelProperty("دوره")
    private String periodPersianMonthDate;
    @ExcelProperty("شماره مستمری")
    private String pensionerNumber;
}
