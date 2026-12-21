package ir.tamin.finance.payment.rest.controller.customerclub;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubAggregateAccountSettingGetService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${path.customer-club}/aggregate-account-setting")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class CustomerClubAggregateAccountSettingController {

    private final CustomerClubAggregateAccountSettingGetService service;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping
    public ApiResponse<PagedResult<AggregateAccountSettingResult>> search(@ModelAttribute PagedRequest request) {
        var settingPaymentGroupResult = service.get(pagedRestMapper.toCommand(request));
        return ApiResponse.ok(settingPaymentGroupResult);
    }

}
