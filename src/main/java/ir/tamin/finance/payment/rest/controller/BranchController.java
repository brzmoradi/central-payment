package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.branch.BranchCountResult;
import ir.tamin.finance.payment.dto.branch.BranchGetAllResult;
import ir.tamin.finance.payment.dto.branch.BranchUpdateResult;
import ir.tamin.finance.payment.dto.province.ProvinceTreeResultList;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.branch.BranchUpdateRequest;
import ir.tamin.finance.payment.rest.mapper.BranchRestMapper;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.BranchCountWrapperService;
import ir.tamin.finance.payment.service.BranchService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ir.tamin.finance.payment.constant.Messages.BRANCHES_UPDATED_SUCCESSFULLY_MESSAGE;
import static ir.tamin.finance.payment.constant.Messages.BRANCH_UPDATED_SUCCESSFULLY_MESSAGE;
import static ir.tamin.finance.payment.constant.RoleConstants.ADMIN;
import static ir.tamin.finance.payment.constant.RoleConstants.DEFAULT_ROLE;
import static ir.tamin.finance.payment.constant.RoleConstants.OWNER;

@RequiredArgsConstructor
@RestController
@RequestMapping("/${central-payment.version}/branches")
public class BranchController {

    private final BranchService branchService;
    private final BranchRestMapper branchRestMapper;
    private final MessageResourceHelper messageResourceHelper;
    private final BranchCountWrapperService branchCountWrapperService;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({ADMIN, OWNER})
    @PutMapping
    public ApiResponse<Void> syncBranches() {
        branchService.syncBranches();
        return ApiResponse.ok(messageResourceHelper.getMessage(BRANCHES_UPDATED_SUCCESSFULLY_MESSAGE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @PutMapping("/{id}")
    public ApiResponse<BranchUpdateResult> update(@PathVariable Integer id, @RequestBody @Validated BranchUpdateRequest request) {
        var command = branchRestMapper.toBranchUpdateCommand(id, request);
        var result = branchService.updateBranch(command);
        return ApiResponse.created(result, messageResourceHelper.getMessage(BRANCH_UPDATED_SUCCESSFULLY_MESSAGE));
    }

    @RolesAllowed({DEFAULT_ROLE})
    @GetMapping("/code/{code}")
    public ApiResponse<BranchGetAllResult> findBranchByCode(@PathVariable String code) {
        return ApiResponse.ok(branchService.findBranchByCode(code));
    }

    @RolesAllowed({DEFAULT_ROLE})
    @GetMapping("/count")
    public ApiResponse<PagedResult<BranchCountResult>> findBranchCount() {
        return ApiResponse.ok(branchCountWrapperService.getAll());
    }

    @RolesAllowed({DEFAULT_ROLE})
    @GetMapping("/provinces")
    public ApiResponse<ProvinceTreeResultList> getAllProvincialBranches(@ModelAttribute PagedRequest pagedRequest) {
        return ApiResponse.ok(branchService.getAllProvincialBranches(pagedRestMapper.toCommand(pagedRequest)));
    }

}
