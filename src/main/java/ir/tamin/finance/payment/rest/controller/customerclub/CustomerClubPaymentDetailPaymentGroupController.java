package ir.tamin.finance.payment.rest.controller.customerclub;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentGroupDetailService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ir.tamin.finance.payment.constant.RoleConstants.ADMIN;
import static ir.tamin.finance.payment.constant.RoleConstants.OWNER;

@RestController
@RequestMapping(value = "/v1/customer-club/payment-group")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class CustomerClubPaymentDetailPaymentGroupController {

    private final CustomerClubPaymentGroupDetailService customerClubPaymentGroupDetailService;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER,RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/{groupId}/search")
    public ApiResponse<PagedResult<CustomerClubPaymentResult>> search(@PathVariable Long groupId, @ModelAttribute PagedRequest request) {
        var result = customerClubPaymentGroupDetailService.getList(groupId, pagedRestMapper.toCommand(request));
        return ApiResponse.ok(result);
    }

}
