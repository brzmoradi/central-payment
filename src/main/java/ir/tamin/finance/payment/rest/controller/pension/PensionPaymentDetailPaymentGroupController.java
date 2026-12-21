package ir.tamin.finance.payment.rest.controller.pension;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.pension.PensionPaymentGroupDetailService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/pension/payment-group")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class PensionPaymentDetailPaymentGroupController {

    private final PensionPaymentGroupDetailService pensionPaymentGroupDetailService;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER , RoleConstants.PENSION_ADMIN})
    @GetMapping("/{groupId}/search")
    public ApiResponse<PagedResult<PensionPaymentResult>> search(@PathVariable Long groupId, @ModelAttribute PagedRequest request) {
        var result = pensionPaymentGroupDetailService.getList(groupId, pagedRestMapper.toCommand(request));
        return ApiResponse.ok(result);
    }

}
