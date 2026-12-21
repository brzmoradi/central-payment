package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.pension.PensionPaymentGroupSearchService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/pension/payment-group")
@RequiredArgsConstructor
public class PensionPaymentGroupSearchController {
    private final PagedRestMapper pagedRestMapper;
    private final PensionPaymentGroupSearchService pensionPaymentGroupSearchService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @GetMapping("/search")
    public ApiResponse<PagedResult<PaymentGroupResult>> search(@ModelAttribute PagedRequest request) {
        return ApiResponse.ok(pensionPaymentGroupSearchService.search(pagedRestMapper.toCommand(request)));
    }
}
