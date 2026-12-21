package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.file.type.FileTypeResult;
import ir.tamin.finance.payment.rest.controller.swagger.FileTypeDocument;
import ir.tamin.finance.payment.service.FileTypeWrapperService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${central-payment.version}/file-type")
@RequiredArgsConstructor
public class FileTypeController implements FileTypeDocument {

    private final FileTypeWrapperService fileTypeWrapperService;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping("/control")
    public ApiResponse<PagedResult<FileTypeResult>> getAllControlTypes() {
        return ApiResponse.ok(fileTypeWrapperService.getAllControlTypes());
    }

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping("/payment")
    public ApiResponse<PagedResult<FileTypeResult>> getAllPaymentTypes() {
        return ApiResponse.ok(fileTypeWrapperService.getAllPaymentTypes());
    }
}
