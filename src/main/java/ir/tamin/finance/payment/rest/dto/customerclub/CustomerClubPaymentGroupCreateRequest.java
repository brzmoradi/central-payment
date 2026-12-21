package ir.tamin.finance.payment.rest.dto.customerclub;

import ir.tamin.finance.payment.rest.dto.payment.list.CreatePaymentListRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CustomerClubPaymentGroupCreateRequest extends CreatePaymentListRequest {

    private Integer applicationType;
    private String storeId;
    private String firstName;
    private String lastName;
    private String nationalCode;

}
