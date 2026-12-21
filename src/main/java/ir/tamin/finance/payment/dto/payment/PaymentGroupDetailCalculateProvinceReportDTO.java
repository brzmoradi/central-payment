package ir.tamin.finance.payment.dto.payment;

public record PaymentGroupDetailCalculateProvinceReportDTO(
                                                           String provinceCode,
                                                           String provinceName,
                                                           Long count,
                                                           Long sumAmount) {
}
