package ir.tamin.finance.payment.rest.controller.customerclub;


import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.notify.NotifyActionResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubNotifyActionService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/customer-club/notify-action")
@RequiredArgsConstructor
public class CustomerClubNotifyActionController {

    private final CustomerClubNotifyActionService customerClubNotifyActionService;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping
    public ApiResponse<PagedResult<NotifyActionResult>> getCustomerClubNotifyActions(@ModelAttribute PagedRequest pagedRequest) {
        var pagedCommand = pagedRestMapper.toCommand(pagedRequest);
        return ApiResponse.ok(customerClubNotifyActionService.findAll(pagedCommand));
    }
}
