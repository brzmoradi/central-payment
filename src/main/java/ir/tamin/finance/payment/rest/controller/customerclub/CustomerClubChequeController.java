package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.dto.payment.ChequeResult;
import ir.tamin.finance.payment.rest.controller.swagger.ChequeDocument;
import ir.tamin.finance.payment.rest.dto.payment.cheque.CreateChequeRequest;
import ir.tamin.finance.payment.rest.dto.payment.cheque.UpdateChequeRequest;
import ir.tamin.finance.payment.rest.mapper.ChequeRestMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubChequeService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${path.customer-club}/cheque/payment-group/{groupId}")
@RequiredArgsConstructor
public class CustomerClubChequeController implements ChequeDocument {

    private final ChequeRestMapper chequeRestMapper;
    private final CustomerClubChequeService chequeAbstractService;

    @PostMapping
    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    public ApiResponse<ChequeResult> createCheque(@PathVariable Long groupId, @RequestBody @Valid CreateChequeRequest request) {
        var createChequeCommand = chequeRestMapper.toCommand(request);
        var chequeResult = chequeAbstractService.createCheque(groupId, createChequeCommand);
        return ApiResponse.ok(chequeResult);
    }


    @PutMapping
    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    public ApiResponse<ChequeResult> updateCheque(@PathVariable Long groupId, @RequestBody @Valid @NonNull UpdateChequeRequest request) {
        var updateChequeCommand = chequeRestMapper.toCommand(request);
        var chequeResult = chequeAbstractService.updateCheque(groupId, updateChequeCommand);
        return ApiResponse.ok(chequeResult);
    }


    @DeleteMapping
    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    public ApiResponse<ChequeResult> deleteCheque(@PathVariable Long groupId) {
        chequeAbstractService.deleteCheque(groupId);
        return ApiResponse.ok();
    }
}
