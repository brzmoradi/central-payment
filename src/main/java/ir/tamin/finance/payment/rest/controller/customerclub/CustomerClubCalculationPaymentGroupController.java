package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.createlist.CreatePaymentListResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentByBankResult;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.customerclub.CustomerClubPaymentGroupCreateRequest;
import ir.tamin.finance.payment.rest.mapper.CreatePaymentListMapper;
import ir.tamin.finance.payment.rest.mapper.CustomerClubPaymentCreateMapper;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentGroupCalculateDetailService;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentGroupCalculateService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping(value = "/v1/customer-club/payment-group/calculation")
@RequiredArgsConstructor
public class CustomerClubCalculationPaymentGroupController {

    private final CustomerClubPaymentGroupCalculateService customerClubPaymentGroupCalculateService;
    private final CustomerClubPaymentGroupCalculateDetailService customerClubPaymentGroupCalculateDetailService;
    private final CustomerClubPaymentCreateMapper mapper;
    private final PagedRestMapper pagedRestMapper;
    private final CreatePaymentListMapper createPaymentListMapper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping("/banks/system/{systemId}")
    public ApiResponse<PagedResult<CalculatePaymentByBankResult>> calculatePaymentsByBanks(@PathVariable Integer systemId, @Valid @RequestBody CustomerClubPaymentGroupCreateRequest createPensionPaymentListRequest) {
        List<CalculatePaymentByBankResult> results = customerClubPaymentGroupCalculateService.calculateByBanks(mapper.toCommand(createPensionPaymentListRequest), systemId);
        return ApiResponse.ok(PagedResult.<CalculatePaymentByBankResult>builder().total(results.size()).list(results).build());
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping("/system/{systemId}")
    public ApiResponse<CreatePaymentListResult> calculatePayments(@Valid @RequestBody CustomerClubPaymentGroupCreateRequest createPensionPaymentListRequest, @PathVariable Integer systemId) {
        CreatePaymentListResult calculatePaymentsResult = customerClubPaymentGroupCalculateService.calculate(mapper.toCommand(createPensionPaymentListRequest), systemId);
        return ApiResponse.ok(calculatePaymentsResult);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping("/details-list/system/{systemId}")
    public ApiResponse<PagedResult<CustomerClubPaymentResult>> getPayments(@Valid @RequestBody CustomerClubPaymentGroupCreateRequest customerClubPaymentGroupCreateRequest,
                                                                           @PathVariable Integer systemId,
                                                                           @ModelAttribute PagedRequest request) {
        return ApiResponse.ok(customerClubPaymentGroupCalculateDetailService
                .getList(createPaymentListMapper.toCommand(customerClubPaymentGroupCreateRequest), systemId, pagedRestMapper.toCommand(request)));
    }


}
