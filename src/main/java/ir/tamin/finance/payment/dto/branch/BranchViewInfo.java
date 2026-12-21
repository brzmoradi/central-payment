package ir.tamin.finance.payment.dto.branch;

public interface BranchViewInfo {
    String getProvinceCode();
    String getProvinceName();
    String getCityCode();
    String getCityName();
    String getBranchCode();
    String getBranchName();
    String getBranchKind();
    String getManagementCode();
    String getManagementName();
    Character getActiveCode();
}