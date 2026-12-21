package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.file.CreateFileStorageResult;
import ir.tamin.finance.payment.rest.controller.swagger.FileStorageDocument;
import ir.tamin.finance.payment.service.customerclub.CustomerClubFileStorageService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping(value = "/${path.customer-club}/files")
@RequiredArgsConstructor
public class CustomerClubFileStorageController implements FileStorageDocument {

    private final CustomerClubFileStorageService fileStorageService;
    private final MessageResourceHelper messageResourceHelper;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/{id}")
    public ApiResponse<CreateFileStorageResult> get(@PathVariable Long id) throws IOException {
        CreateFileStorageResult createFileStorageResult = fileStorageService.get(id);
        return ApiResponse.ok(createFileStorageResult);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) throws IOException {
        fileStorageService.deleteById(id);
        return ApiResponse.ok(messageResourceHelper.getMessage("file.deleted.success"));
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/payment-group/{groupId}/control")
    public ApiResponse<PagedResult<CreateFileStorageResult>> getControlFileByGroupId(@PathVariable Long groupId) {
        List<CreateFileStorageResult> filesByPaymentsGroupResult = fileStorageService.getControlFilesByPaymentGroupId(groupId);
        return ApiResponse.ok(PagedResult.<CreateFileStorageResult>builder()
                .list(filesByPaymentsGroupResult)
                .total(filesByPaymentsGroupResult.size())
                .build());
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/payment-group/{groupId}/payment")
    public ApiResponse<PagedResult<CreateFileStorageResult>> getPaymentFileByGroupId(@PathVariable Long groupId) {
        List<CreateFileStorageResult> filesByPaymentsGroupResult = fileStorageService.getPaymentFilesByPaymentGroupId(groupId);
        return ApiResponse.ok(PagedResult.<CreateFileStorageResult>builder()
                .list(filesByPaymentsGroupResult)
                .total(filesByPaymentsGroupResult.size())
                .build());
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/{id}/download")
    public ResponseEntity<InputStreamResource> downloadFile(@PathVariable Long id) {
        CreateFileStorageResult createFileStorageResult = fileStorageService.get(id);
        InputStream inputStream = fileStorageService.getFileStream(id);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDisposition(
                ContentDisposition.builder("attachment")
                        .filename(createFileStorageResult.getFileName() + ".zip", StandardCharsets.UTF_8)
                        .build()
        );
        return ResponseEntity.ok()
                .headers(headers)
                .body(new InputStreamResource(inputStream));
    }
}
