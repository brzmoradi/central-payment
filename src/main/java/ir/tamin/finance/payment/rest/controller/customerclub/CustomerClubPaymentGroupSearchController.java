package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentGroupSearchService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/customer-club/payment-group")
@RequiredArgsConstructor
public class CustomerClubPaymentGroupSearchController {
    private final PagedRestMapper pagedRestMapper;
    private final CustomerClubPaymentGroupSearchService clubPaymentGroupSearchService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/search")
    public ApiResponse<PagedResult<PaymentGroupResult>> search(@ModelAttribute PagedRequest request) {
        return ApiResponse.ok(clubPaymentGroupSearchService.search(pagedRestMapper.toCommand(request)));
    }
}