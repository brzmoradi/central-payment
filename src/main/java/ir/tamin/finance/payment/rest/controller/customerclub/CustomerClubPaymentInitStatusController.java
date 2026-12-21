package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentWithPredicateResult;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentRetrieveInitStatusService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/customer-club/payments/init-status")
@RequiredArgsConstructor
public class CustomerClubPaymentInitStatusController {

    private final CustomerClubPaymentRetrieveInitStatusService service;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping
    public ApiResponse<PagedResult<CustomerClubPaymentResult>> getCandidateCustomerClubPayments(@ModelAttribute PagedRequest pageRequest) {
        var result = service.retrieveInitPayments(pagedRestMapper.toCommand(pageRequest));
        return ApiResponse.ok(result);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/calculation")
    public ApiResponse<CalculatePaymentWithPredicateResult> calculationCandidateCustomerClubPayments(@ModelAttribute PagedRequest pageRequest) {
        var result = service.calculatePaymentWithPredicate(pagedRestMapper.toCommand(pageRequest));
        return ApiResponse.ok(result);
    }

}
