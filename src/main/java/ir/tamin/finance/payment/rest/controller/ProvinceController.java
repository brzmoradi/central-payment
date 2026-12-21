package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.dto.province.ProvinceResultList;
import ir.tamin.finance.payment.service.ProvinceService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/${central-payment.version}/provinces")
@SecurityRequirement(name = "bearerAuth")
public class ProvinceController {
    private final ProvinceService provinceService;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping
    public ApiResponse<ProvinceResultList> getAllProvinces() {
        return ApiResponse.ok(provinceService.getAllProvinces());
    }
}
