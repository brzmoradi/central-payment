package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.customerclub.store.CustomerClubStoreDTO;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubStoreService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/customer-club/store")
@RequiredArgsConstructor
public class CustomerClubStoreController {

    private final CustomerClubStoreService customerClubStoreService;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/search")
    public ApiResponse<PagedResult<CustomerClubStoreDTO>> getStores(@ModelAttribute PagedRequest request) {
        var command = pagedRestMapper.toCommand(request);
        PagedResult<CustomerClubStoreDTO> stores = customerClubStoreService.getStores(command.filter());
        return ApiResponse.ok(stores);
    }

}
