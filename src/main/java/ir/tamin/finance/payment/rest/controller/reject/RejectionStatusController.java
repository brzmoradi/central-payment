package ir.tamin.finance.payment.rest.controller.reject;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.RejectionStatusResult;
import ir.tamin.finance.payment.service.RejectionStatusWrapperService;
import ir.tamin.framework.ws.rest.security.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/payment-reject/reject-statuses")
@RequiredArgsConstructor
public class RejectionStatusController {

    private final RejectionStatusWrapperService service;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE, RoleConstants.ADMIN, RoleConstants.OWNER})
    @GetMapping
    public ApiResponse<PagedResult<RejectionStatusResult>> getAll() {
        PagedResult<RejectionStatusResult> rejectionStatus = service.getRejectionStatus();
        return ApiResponse.ok(rejectionStatus);
    }
}
