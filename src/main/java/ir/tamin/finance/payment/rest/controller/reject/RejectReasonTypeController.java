package ir.tamin.finance.payment.rest.controller.reject;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.RejectedReasonTypeResult;
import ir.tamin.finance.payment.service.BankRejectedReasonTypeService;
import ir.tamin.framework.ws.rest.security.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ir.tamin.finance.payment.constant.RoleConstants.ADMIN;
import static ir.tamin.finance.payment.constant.RoleConstants.OWNER;

@RestController
@RequestMapping(value = "/v1/payment-reject/reject-reason-types")
@RequiredArgsConstructor
public class RejectReasonTypeController {

    private final BankRejectedReasonTypeService rejectReasonTypeService;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE, RoleConstants.ADMIN, RoleConstants.OWNER})
    @GetMapping
    public ApiResponse<PagedResult<RejectedReasonTypeResult>> getAll() {
        var result = rejectReasonTypeService.getAll();
        return ApiResponse.ok(result);
    }
}
