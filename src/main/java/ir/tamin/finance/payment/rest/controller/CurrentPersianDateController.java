package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.rest.dto.date.LocalPersianDateResponse;
import ir.tamin.finance.payment.rest.mapper.PersianDateMapper;
import ir.tamin.finance.payment.service.LocalPersianDateService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/${central-payment.version}/current-persian-date")
public class CurrentPersianDateController {

    private final LocalPersianDateService localPersianDateService;

    @RolesAllowed(RoleConstants.DEFAULT_ROLE)
    @GetMapping
    public ApiResponse<LocalPersianDateResponse> getCurrentPersianDate() {
        return ApiResponse.ok(PersianDateMapper.map(localPersianDateService.currentPersianDate()));
    }
}
