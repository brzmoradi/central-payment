package ir.tamin.finance.payment.rest.controller.customerclub;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.service.report.customerclub.CustomerClubPaymentGroupDetailIssuanceReportService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/v1/customer-club/payment-group")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class CustomerClubIssuanceReportPaymentGroupDetailController {

    private final CustomerClubPaymentGroupDetailIssuanceReportService service;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/{groupId}/issuance-report")
    public ResponseEntity<byte[]> getIssuanceReport(@PathVariable Long groupId) {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=data.zip")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(service.getPaymentGroupDetailReport(groupId));
    }
}
