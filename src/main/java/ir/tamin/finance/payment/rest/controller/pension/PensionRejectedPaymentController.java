package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.rejectedpayment.CustomerClubRejectedPaymentResult;
import ir.tamin.finance.payment.dto.rejectedpayment.PensionRejectedPaymentResult;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCalculateDTO;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.rejectedPayment.RejectedPaymentRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.pension.PensionRejectedPaymentApprovedService;
import ir.tamin.finance.payment.service.pension.PensionRejectedPaymentService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${path.pension}/rejected-payments")
@RequiredArgsConstructor
public class PensionRejectedPaymentController {

    private final PagedRestMapper pagedRestMapper;
    private final PensionRejectedPaymentService rejectedPaymentService;
    private final PensionRejectedPaymentApprovedService pensionRejectedPaymentApprovedService;


    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @GetMapping("/search")
    public ApiResponse<PagedResult<PensionRejectedPaymentResult>> getAll(@ModelAttribute PagedRequest request) {
        var command = pagedRestMapper.toCommand(request);
        var result = rejectedPaymentService.search(command);

        return ApiResponse.ok(result);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @GetMapping("/calculation")
    public ApiResponse<RejectedPaymentCalculateDTO> calculate(@ModelAttribute PagedRequest request) {
        var command = pagedRestMapper.toCommand(request);
        var result = rejectedPaymentService.calculationRejectedPayment(command);

        return ApiResponse.ok(result);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/remove")
    public ApiResponse<PagedResult<CustomerClubRejectedPaymentResult>> remove(@RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        rejectedPaymentService.removeRejectedPaymentWithNoGroup(rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/approve")
    public ApiResponse<?> approveBankWithNoGroup(@RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        rejectedPaymentService.approveRejectedPaymentWithNoGroup(rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @GetMapping("/payment-group/{paymentGroupId}/search")
    public ApiResponse<PagedResult<?>> getAllWithPaymentGroupId(@PathVariable Long paymentGroupId, @ModelAttribute PagedRequest request) {
        var command = pagedRestMapper.toCommand(request);
        var result = rejectedPaymentService.searchWithGroupId(paymentGroupId, command);

        return ApiResponse.ok(result);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/payment-group/{paymentGroupId}/remove")
    public ApiResponse<PagedResult<CustomerClubRejectedPaymentResult>> remove(@PathVariable Long paymentGroupId, @RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        pensionRejectedPaymentApprovedService.remove(paymentGroupId, rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @GetMapping("/payment-group/{paymentGroupId}/calculation")
    public ApiResponse<RejectedPaymentCalculateDTO> calculateAllWithGroupId(@PathVariable Long paymentGroupId, @ModelAttribute PagedRequest request) {
        var command = pagedRestMapper.toCommand(request);
        var result = rejectedPaymentService.calculationRejectedPayment(paymentGroupId, command);

        return ApiResponse.ok(result);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PutMapping("/approve-bank/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveBank(@PathVariable Long paymentGroupId) {
        pensionRejectedPaymentApprovedService.approveBankRejected(paymentGroupId);
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PutMapping("/approve-origin-systems/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveOriginSystems(@PathVariable Long paymentGroupId) {
        pensionRejectedPaymentApprovedService.approveOriginSystems(paymentGroupId);
        return ApiResponse.ok();
    }


    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PutMapping("/approve-internal-systems/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveInternalSystems(@PathVariable Long paymentGroupId) {
        pensionRejectedPaymentApprovedService.approveInternalSystems(paymentGroupId);
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PutMapping("/specific/approve-bank/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveSpecificBank(@PathVariable Long paymentGroupId, @RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        pensionRejectedPaymentApprovedService.approveBankRejected(paymentGroupId, rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }


    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PutMapping("/specific/approve-origin-systems/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveSpecificOriginSystems(@PathVariable Long paymentGroupId, @RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        pensionRejectedPaymentApprovedService.approveOriginSystems(paymentGroupId, rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }


    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PutMapping("/specific/approve-internal-systems/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveSpecificInternalSystems(@PathVariable Long paymentGroupId, @RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        pensionRejectedPaymentApprovedService.approveInternalSystems(paymentGroupId, rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }

}
