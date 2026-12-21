package ir.tamin.finance.payment.dto.report.csv;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder(value = {"nationalCode", "accountNumber", "firstName", "lastName", "insuranceNumber", "pensionId", "paymentMode", "coWorker", "provinceCode", "provinceName", "fatherName", "lastName", "firstName"})
public class PensionPaymentGroupDetailDTO implements ReportCSVMarker {
    @JsonProperty("کد ملی")
    private String nationalCode;
    @JsonProperty("شماره حساب")
    private String accountNumber;
    @JsonProperty("نام")
    private String firstName;
    @JsonProperty("نام خانوادگی")
    private String lastName;
    @JsonProperty("شماره بیمه")
    private String insuranceNumber;
    @JsonProperty("شماره مستمری")
    private String pensionId;
    @JsonProperty("نوع پرداخت")
    private String paymentMode;
    @JsonProperty("همکار / غیر همکار")
    private String coworker;
    @JsonProperty("کد استان")
    private String provinceCode;
    @JsonProperty("نام استان")
    private String provinceName;
    @JsonProperty("کد شعبه")
    private String branchCode;
    @JsonProperty("نام شعبه")
    private String branchName;
    @JsonProperty("کد الفبا")
    private String alphabetCode;
    @JsonProperty("نام الفبا")
    private String alphabetName;
    @JsonProperty("مبلغ")
    private String amount;
    @JsonProperty("شروع دوره محاسبه")
    private String calculateStartPersianDate;
    @JsonProperty("پایان دوره محاسبه")
    private String calculateEndPersianDate;
    @JsonProperty("تایید مسئول مستمری")
    private String confirmPensionUserId;
}
