package ir.tamin.finance.payment.dto.report.csv;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import ir.tamin.finance.payment.configuration.jackson.ShamsiDateSerializer;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@JsonPropertyOrder({"firstName", "lastName", "nationalCode", "nationality", "alphabetCode", "alphabetLetter","lastStatus", "amount", "subSystemCode", "subSystemTitle", "coworker", "pensionerNumber", "bankTitle", "bankCode", "branchTitle", "branchCode", "cityName", "cityCode", "provinceCode", "provinceName" ,"calculateStartPersianDate","calculateEndPersianDate" })
public class IssuancePensionPaymentReportCsvDTO {

    @JsonProperty("شناسه پرداخت متمرکز")
    private Long paymentId;

    @JsonProperty("نام")
    private String firstName;

    @JsonProperty("نام خانوادگی")
    private String lastName;

    @JsonProperty("کد ملی")
    private String nationalCode;

    @JsonProperty("ملیت")
    private String nationality;

    @JsonProperty("کد الفبا")
    private Integer alphabetCode;

    @JsonProperty("حرف الفبا")
    private String alphabetLetter;

    @JsonProperty("مبلغ")
    private Long amount;

    @JsonProperty("کد نوع پرداخت")
    private String subSystemCode;

    @JsonProperty("نوع پرداخت")
    private String subSystemTitle;

    @JsonProperty("همکار/غیرهمکار")
    private String coworker;

    @JsonProperty("شماره مستمری")
    private String pensionerNumber;

    @JsonProperty("بانک")
    private String bankTitle;

    @JsonProperty("کد بانک")
    private String bankCode;

    @JsonProperty("شعبه")
    private String branchTitle;

    @JsonProperty("کد شعبه")
    private String branchCode;

    @JsonProperty("شهر")
    private String cityName;

    @JsonProperty("کد شهر")
    private String cityCode;

    @JsonProperty("کد استان")
    private String provinceCode;

    @JsonProperty("استان")
    private String provinceName;

    @JsonProperty("شروع دوره محاسبه")
    private String calculateStartPersianDate;

    @JsonProperty("پایان دوره محاسبه")
    private String calculateEndPersianDate;

    @JsonProperty("تایید مسئول مستمری")
    private String pensionConfirmUser;

    @JsonProperty("تاریخ تایید مسئول مستمری")
    private String pensionConfirmPersianDate;

    @JsonProperty("تایید مسئول مالی")
    private String financialConfirmUser;

    @JsonProperty("تاریخ تایید مسئول مالی")
    private String financialConfirmPersianDate;

    @JsonProperty("تایید رئیس شعبه")
    private String branchManagerConfirmUser;

    @JsonProperty("تاریخ تایید رئیس شعبه")
    private String branchManagerConfirmPersianDate;

    @JsonProperty("وضعیت پرداخت")
    private String lastStatus;

}
