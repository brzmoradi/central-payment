package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.bank.BankCreationCommand;
import ir.tamin.finance.payment.dto.bank.BankResult;
import ir.tamin.finance.payment.dto.bank.BankUpdateCommand;
import ir.tamin.finance.payment.rest.controller.swagger.BankDocument;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.bank.BankRequest;
import ir.tamin.finance.payment.rest.dto.bank.UpdateBankFileHandleTypeRequest;
import ir.tamin.finance.payment.rest.mapper.BankRestMapper;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.BankService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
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

import static ir.tamin.finance.payment.constant.Messages.BANK_CREATION_SUCCESSFULLY_MESSAGE;

@RestController
@RequestMapping(value = "/${central-payment.version}/banks")
@RequiredArgsConstructor
public class BankController implements BankDocument {

    private final BankRestMapper bankRestMapper;
    private final PagedRestMapper pagedRestMapper;
    private final BankService bankService;
    private final MessageResourceHelper messageResourceHelper;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping("/{id}")
    public ApiResponse<BankResult> get(@PathVariable Integer id) {
        BankResult bankResult = bankService.getBankById(id);
        return ApiResponse.ok(bankResult);
    }

    @RolesAllowed({RoleConstants.OWNER, RoleConstants.ADMIN, RoleConstants.DEFAULT_ROLE})
    @GetMapping("/code/{code}")
    public ApiResponse<BankResult> getByCode(@PathVariable String code) {
        BankResult bankResult = bankService.getBankByCode(code);
        return ApiResponse.ok(bankResult);
    }

    @RolesAllowed({RoleConstants.OWNER, RoleConstants.ADMIN})
    @PutMapping("/{id}/file-handle-type")
    public ApiResponse<BankResult> updateFileHandleType(@PathVariable Integer id,
                                                        @Valid @RequestBody UpdateBankFileHandleTypeRequest updateBankFileHandleTypeRequest) {
        BankResult bankResult = bankService.updateBankFileHandleType(id, updateBankFileHandleTypeRequest.bankFileHandleType());
        return ApiResponse.ok(bankResult);
    }


    @PostMapping
    @RolesAllowed({RoleConstants.OWNER, RoleConstants.ADMIN})
    public ApiResponse<BankResult> create(@RequestBody @Valid BankRequest request) {
        BankCreationCommand creationCommand = bankRestMapper.toCreationCommand(request);
        BankResult bankResult = bankService.createBank(creationCommand);
        return ApiResponse.created(bankResult, messageResourceHelper.getMessage(BANK_CREATION_SUCCESSFULLY_MESSAGE));
    }

    @PutMapping("/{id}")
    @RolesAllowed(RoleConstants.OWNER)
    public ApiResponse<BankResult> update(@PathVariable Integer id, @RequestBody BankRequest request) {
        BankUpdateCommand updateCommand = bankRestMapper.toUpdateCommand(request);
        BankResult bankResult = bankService.updateBank(id, updateCommand);
        return ApiResponse.ok(bankResult);
    }

    @GetMapping("/search")
    @RolesAllowed({RoleConstants.OWNER, RoleConstants.ADMIN, RoleConstants.DEFAULT_ROLE})
    public ApiResponse<PagedResult<BankResult>> search(@ModelAttribute PagedRequest request) {
        return ApiResponse.ok(bankService.searchBank(pagedRestMapper.toCommand(request)));
    }

    @GetMapping("/search/active")
    @RolesAllowed({RoleConstants.OWNER, RoleConstants.ADMIN, RoleConstants.DEFAULT_ROLE, RoleConstants.CUSTOMER_CLUB_ADMIN})
    public ApiResponse<PagedResult<BankResult>> getActiveSearch(@ModelAttribute PagedRequest request) {
        return ApiResponse.ok(bankService.getActiveBanks(pagedRestMapper.toCommand(request)));
    }
}
