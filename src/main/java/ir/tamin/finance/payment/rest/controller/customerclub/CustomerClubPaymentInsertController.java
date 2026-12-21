package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentCommand;
import ir.tamin.finance.payment.rest.dto.payment.CustomerClubPaymentRequest;
import ir.tamin.finance.payment.rest.mapper.CustomerClubCreatePaymentMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentInsertService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/customer-club")
@RequiredArgsConstructor
public class CustomerClubPaymentInsertController {

    private final CustomerClubPaymentInsertService customerClubPaymentInsertService;
    private final CustomerClubCreatePaymentMapper customerClubCreatePaymentMapper;

    @PostMapping("/insert")
    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    public ApiResponse<?> createCustomerClubPayment(@Valid @RequestBody CustomerClubPaymentRequest request) {
        CustomerClubPaymentCommand command = customerClubCreatePaymentMapper.map(request);
        customerClubPaymentInsertService.create(command);
        return ApiResponse.ok();
    }

}
