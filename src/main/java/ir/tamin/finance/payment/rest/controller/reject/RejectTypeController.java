package ir.tamin.finance.payment.rest.controller.reject;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.RejectTypeResult;
import ir.tamin.finance.payment.service.RejectedTypeWrapperService;
import ir.tamin.framework.ws.rest.security.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/payment-reject/reject-types")
@SecurityRequirement(name = "bearerAuth")
public class RejectTypeController {

    private final RejectedTypeWrapperService service;


    @RolesAllowed({RoleConstants.DEFAULT_ROLE, RoleConstants.ADMIN, RoleConstants.OWNER})
    @GetMapping
    public ApiResponse<PagedResult<RejectTypeResult>> getAll() {
        var result = service.getAll();
        return ApiResponse.ok(result);
    }

}
