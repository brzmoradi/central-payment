package ir.tamin.finance.payment.service.report;

import ir.tamin.finance.payment.rest.dto.common.FileResponse;

public interface PaymentGroupDetailReportService {

    FileResponse reportByBranch(Long paymentGroupId) throws Exception;

    FileResponse reportByProvince(Long paymentGroupId) throws Exception;
}
