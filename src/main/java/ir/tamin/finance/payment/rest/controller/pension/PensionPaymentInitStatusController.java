package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentWithPredicateResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.pension.PensionPaymentRetrieveInitStatusService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/pension/payments/init-status")
@RequiredArgsConstructor
public class PensionPaymentInitStatusController {

    private final PensionPaymentRetrieveInitStatusService service;
    private final PagedRestMapper pagedRestMapper;


    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @GetMapping
    public ApiResponse<PagedResult<PensionPaymentResult>> getCandidatePensionPayments(@ModelAttribute PagedRequest pageRequest) {
        var result = service.retrieveInitPayments(pagedRestMapper.toCommand(pageRequest));
        return ApiResponse.ok(result);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @GetMapping("/calculation")
    public ApiResponse<CalculatePaymentWithPredicateResult> calculationCandidatePensionPayments(@ModelAttribute PagedRequest pageRequest) {
        var result = service.calculatePaymentWithPredicate(pagedRestMapper.toCommand(pageRequest));
        return ApiResponse.ok(result);
    }

}
