package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.customerclub.applicationtype.CustomerClubApplicationTypeResult;

public interface CustomerClubApplicationTypeService {
    CustomerClubApplicationTypeResult getCustomerClubApplicationType(Integer applicationTypeCode);

    PagedResult<CustomerClubApplicationTypeResult> getCustomerClubApplicationType();
}
