package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.SystemTypePaymentModeService;
import ir.tamin.finance.payment.service.abstraction.SystemTypePaymentModeAbstractService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class SystemTypePaymentModeAbstractServiceImpl implements SystemTypePaymentModeAbstractService {

    private final SystemTypePaymentModeService systemTypePaymentModeService;

    @Override
    public PagedResult<SystemTypePaymentModeResult> getPaymentModes() {
        return systemTypePaymentModeService.getBySystemType(getSystemType());
    }

    public abstract SystemTypeEnum getSystemType();

}
