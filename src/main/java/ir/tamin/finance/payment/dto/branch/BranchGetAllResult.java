package ir.tamin.finance.payment.dto.branch;

public record BranchGetAllResult(Integer id, String code, String name, String provinceCode, String provinceName,
                                 String cityCode, String cityName, String managementCode, String managementName,
                                 String type, String count, boolean active) {
}
