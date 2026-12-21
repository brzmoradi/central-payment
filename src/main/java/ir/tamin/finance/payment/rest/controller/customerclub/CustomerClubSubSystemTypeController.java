package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeGetAllResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubSubSystemTypeService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ir.tamin.finance.payment.constant.RoleConstants.ADMIN;
import static ir.tamin.finance.payment.constant.RoleConstants.OWNER;

@RestController
@RequestMapping(value = "/v1/customer-club/sub-system-type")
@RequiredArgsConstructor
public class CustomerClubSubSystemTypeController {

    private final CustomerClubSubSystemTypeService service;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping
    public ApiResponse<PagedResult<SubSystemTypeGetAllResult>> getCustomerClubSubSystemType(@ModelAttribute PagedRequest request) {
        PagedCommand pagedCommand = pagedRestMapper.toCommand(request);
        var result = service.find(pagedCommand);
        return ApiResponse.ok(result);
    }
}
