package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.rest.controller.swagger.PensionPaymentGroupCreationDocument;
import ir.tamin.finance.payment.rest.dto.payment.list.CreatePensionPaymentListRequest;
import ir.tamin.finance.payment.rest.mapper.CreatePaymentListMapper;
import ir.tamin.finance.payment.service.group.CreatePensionPaymentDetailService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/pension/payment-group")
@RequiredArgsConstructor
public class CreationPaymentGroupPensionController implements PensionPaymentGroupCreationDocument {

    private final CreatePensionPaymentDetailService creationPaymentListService;
    private final CreatePaymentListMapper createPaymentListMapper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/system/{systemId}")
    public ApiResponse<Void> createPensionPaymentGroup(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest, @PathVariable Integer systemId) {
        creationPaymentListService.createList(createPaymentListMapper.toCommand(createPensionPaymentListRequest), systemId);
        return ApiResponse.of(HttpStatus.CREATED);
    }
}
