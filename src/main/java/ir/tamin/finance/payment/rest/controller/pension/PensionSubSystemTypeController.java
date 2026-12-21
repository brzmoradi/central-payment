package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeGetAllResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.pension.PensionSubSystemTypeService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/pension/sub-system-type")
@RequiredArgsConstructor
public class PensionSubSystemTypeController {

    private final PensionSubSystemTypeService service;

    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER , RoleConstants.PENSION_ADMIN})
    @GetMapping
    public ApiResponse<PagedResult<SubSystemTypeGetAllResult>> getPensionSubSystemType(@ModelAttribute PagedRequest request) {
        PagedCommand pagedCommand = pagedRestMapper.toCommand(request);
        var result = service.find(pagedCommand);
        return ApiResponse.ok(result);
    }
}
