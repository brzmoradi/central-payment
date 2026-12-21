package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.createlist.CreatePaymentListResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentByAlphabetResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentByBankResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentBySubTypeResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.rest.controller.swagger.PensionPaymentGroupCalculateDocument;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.payment.list.CreatePensionPaymentListRequest;
import ir.tamin.finance.payment.rest.mapper.CreatePaymentListMapper;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.group.CalculatePensionPaymentGroupService;
import ir.tamin.finance.payment.service.group.ListCalculatePensionPaymentGroupService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/pension/payment-group/calculation")
@RequiredArgsConstructor
public class CalculationPaymentGroupPensionController implements PensionPaymentGroupCalculateDocument {

    private final CalculatePensionPaymentGroupService calculationsPaymentListService;

    private final CreatePaymentListMapper createPaymentListMapper;

    private final ListCalculatePensionPaymentGroupService listCalculatePensionPaymentGroupService;

    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/banks/system/{systemId}")
    public ApiResponse<PagedResult<CalculatePaymentByBankResult>> calculatePaymentsByBanks(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest, @PathVariable Integer systemId) {
        var results = calculationsPaymentListService.calculateByBanks(createPaymentListMapper.toCommand(createPensionPaymentListRequest), systemId);
        return ApiResponse.ok(PagedResult.<CalculatePaymentByBankResult>builder().total(results.size()).list(results).build());
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/sub-system-types/system/{systemId}")
    public ApiResponse<PagedResult<CalculatePaymentBySubTypeResult>> calculatePaymentsBySubSystemTypes(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest, @PathVariable Integer systemId) {
        var results = calculationsPaymentListService.calculateBySubTypes(createPaymentListMapper.toCommand(createPensionPaymentListRequest), systemId);
        return ApiResponse.ok(PagedResult.<CalculatePaymentBySubTypeResult>builder().total(results.size()).list(results).build());
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/alphabet/system/{systemId}")
    public ApiResponse<PagedResult<CalculatePaymentByAlphabetResult>> calculatePaymentsByAlphabet(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest, @PathVariable Integer systemId) {
        var results = calculationsPaymentListService.calculateByAlphabets(createPaymentListMapper.toCommand(createPensionPaymentListRequest), systemId);
        return ApiResponse.ok(PagedResult.<CalculatePaymentByAlphabetResult>builder().total(results.size()).list(results).build());
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/system/{systemId}")
    public ApiResponse<CreatePaymentListResult> calculatePayments(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest, @PathVariable Integer systemId) {
        var calculatePaymentsResult = calculationsPaymentListService.calculate(createPaymentListMapper.toCommand(createPensionPaymentListRequest), systemId);
        return ApiResponse.ok(calculatePaymentsResult);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/details-list/system/{systemId}")
    public ApiResponse<PagedResult<PensionPaymentResult>> getPayments(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest,
                                                                      @PathVariable Integer systemId,
                                                                      @ModelAttribute PagedRequest request) {
        return ApiResponse.ok(listCalculatePensionPaymentGroupService
                .getList(createPaymentListMapper.toCommand(createPensionPaymentListRequest), systemId, pagedRestMapper.toCommand(request)));
    }


}
