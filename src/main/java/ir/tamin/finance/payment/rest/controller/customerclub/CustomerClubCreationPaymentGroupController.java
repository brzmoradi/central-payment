package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentByBankResult;
import ir.tamin.finance.payment.rest.dto.customerclub.CustomerClubPaymentGroupCreateRequest;
import ir.tamin.finance.payment.rest.mapper.CustomerClubPaymentCreateMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentGroupCreateService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/customer-club/payment-group")
@RequiredArgsConstructor
public class CustomerClubCreationPaymentGroupController {

    private final CustomerClubPaymentGroupCreateService customerClubPaymentGroupCreateService;
    private final CustomerClubPaymentCreateMapper mapper;

    @PostMapping("/system/{systemId}")
    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    public ApiResponse<PagedResult<CalculatePaymentByBankResult>> createPaymentGroup(@PathVariable Integer systemId, @Valid @RequestBody CustomerClubPaymentGroupCreateRequest createPensionPaymentListRequest) {
        customerClubPaymentGroupCreateService.createList(mapper.toCommand(createPensionPaymentListRequest), systemId);
        return ApiResponse.ok();
    }
}
