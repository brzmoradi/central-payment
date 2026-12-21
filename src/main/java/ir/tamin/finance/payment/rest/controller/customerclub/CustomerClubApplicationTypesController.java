package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.customerclub.applicationtype.CustomerClubApplicationTypeResult;
import ir.tamin.finance.payment.service.customerclub.CustomerClubApplicationTypeService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "${path.customer-club}/application-types")
@RequiredArgsConstructor
public class CustomerClubApplicationTypesController {

    private final CustomerClubApplicationTypeService service;

    @GetMapping
    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER , RoleConstants.CUSTOMER_CLUB_ADMIN})
    public ApiResponse<PagedResult<CustomerClubApplicationTypeResult>> getCustomerClubApplicationType() {
        return ApiResponse.ok(service.getCustomerClubApplicationType());
    }
}
