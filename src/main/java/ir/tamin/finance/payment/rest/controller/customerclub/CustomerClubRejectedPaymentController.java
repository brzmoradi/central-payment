package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.rejectedpayment.CustomerClubRejectedPaymentResult;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCalculateDTO;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.rejectedPayment.RejectedPaymentRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubRejectedPaymentApprovedService;
import ir.tamin.finance.payment.service.customerclub.CustomerClubRejectedPaymentService;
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
@RequestMapping(value = "${path.customer-club}/rejected-payments")
@RequiredArgsConstructor
public class CustomerClubRejectedPaymentController {

    private final PagedRestMapper pagedRestMapper;
    private final CustomerClubRejectedPaymentService rejectedPaymentService;
    private final CustomerClubRejectedPaymentApprovedService customerClubRejectedPaymentApprovedService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/search")
    public ApiResponse<PagedResult<CustomerClubRejectedPaymentResult>> getAll(@ModelAttribute PagedRequest request) {
        var command = pagedRestMapper.toCommand(request);
        var result = rejectedPaymentService.search(command);

        return ApiResponse.ok(result);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/calculation")
    public ApiResponse<RejectedPaymentCalculateDTO> calculate(@ModelAttribute PagedRequest request) {
        var command = pagedRestMapper.toCommand(request);
        var result = rejectedPaymentService.calculationRejectedPayment(command);

        return ApiResponse.ok(result);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping("/remove")
    public ApiResponse<PagedResult<CustomerClubRejectedPaymentResult>> remove(@RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        rejectedPaymentService.removeRejectedPaymentWithNoGroup(rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping("/approve")
    public ApiResponse<?> approveBankWithNoGroup(@RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        rejectedPaymentService.approveRejectedPaymentWithNoGroup(rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/payment-group/{paymentGroupId}/search")
    public ApiResponse<PagedResult<CustomerClubRejectedPaymentResult>> getAllWithGroupId(@PathVariable Long paymentGroupId, @ModelAttribute PagedRequest request) {
        var command = pagedRestMapper.toCommand(request);
        var result = rejectedPaymentService.searchWithGroupId(paymentGroupId, command);

        return ApiResponse.ok(result);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping("/payment-group/{paymentGroupId}/remove")
    public ApiResponse<PagedResult<CustomerClubRejectedPaymentResult>> removeWithGroup(@PathVariable Long paymentGroupId, @RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        customerClubRejectedPaymentApprovedService.remove(paymentGroupId, rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }



    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/payment-group/{paymentGroupId}/calculation")
    public ApiResponse<RejectedPaymentCalculateDTO> calculateAllWithGroupId(@PathVariable Long paymentGroupId, @ModelAttribute PagedRequest request) {
        var command = pagedRestMapper.toCommand(request);
        var result = rejectedPaymentService.calculationRejectedPayment(paymentGroupId, command);

        return ApiResponse.ok(result);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PutMapping("/approve-bank/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveBank(@PathVariable Long paymentGroupId) {
        customerClubRejectedPaymentApprovedService.approveBankRejected(paymentGroupId);
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PutMapping("/approve-origin-systems/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveOriginSystems(@PathVariable Long paymentGroupId) {
        customerClubRejectedPaymentApprovedService.approveOriginSystems(paymentGroupId);
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PutMapping("/approve-internal-systems/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveInternalSystems(@PathVariable Long paymentGroupId) {
        customerClubRejectedPaymentApprovedService.approveInternalSystems(paymentGroupId);
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PutMapping("/specific/approve-bank/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveSpecificBank(@PathVariable Long paymentGroupId, @RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        customerClubRejectedPaymentApprovedService.approveBankRejected(paymentGroupId, rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PutMapping("/specific/approve-origin-systems/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveSpecificOriginSystems(@PathVariable Long paymentGroupId, @RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        customerClubRejectedPaymentApprovedService.approveOriginSystems(paymentGroupId, rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PutMapping("/specific/approve-internal-systems/payment-group/{paymentGroupId}")
    public ApiResponse<?> approveSpecificInternalSystems(@PathVariable Long paymentGroupId, @RequestBody @Valid RejectedPaymentRequest rejectedPaymentRequest) {
        customerClubRejectedPaymentApprovedService.approveInternalSystems(paymentGroupId, rejectedPaymentRequest.rejectedPaymentIds());
        return ApiResponse.ok();
    }
}
