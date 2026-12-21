package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.rest.dto.bank.QueryPaymentsConditionForCreateFileRequest;
import ir.tamin.finance.payment.rest.mapper.QueryPaymentsConditionForCreateFileRestMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubGenerateAndSaveFileService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "${path.customer-club}/payments/init-status/export-bank-file")
@RequiredArgsConstructor
public class CustomerClubQueryBankFileFromPaymentWithInitStatusController {

    private final QueryPaymentsConditionForCreateFileRestMapper queryPaymentsConditionForCreateFileMapper;

    private final CustomerClubGenerateAndSaveFileService customerClubGenerateAndSaveFileService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping
    public ResponseEntity<byte[]> export(@Valid @RequestBody QueryPaymentsConditionForCreateFileRequest request) {
        var fileDTO = customerClubGenerateAndSaveFileService.generate(queryPaymentsConditionForCreateFileMapper.toCommand(request));
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + fileDTO.getFileName() + ".zip" + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(fileDTO.getFileContent());
    }
}
