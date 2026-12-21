package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.payment.CalculatePaymentGroupForPaymentFileResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.CalculatePaymentGroupForPaymentFileRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.CalculatePaymentGroupForPaymentFileAbstractService;
import ir.tamin.finance.payment.util.PersianDateUtils;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public abstract class CalculatePaymentGroupForPaymentFileAbstractServiceImpl implements CalculatePaymentGroupForPaymentFileAbstractService {

    private final CalculatePaymentGroupForPaymentFileRepository repository;
    private final SystemTypeService systemTypeService;

    @Override
    public CalculatePaymentGroupForPaymentFileResult calculatePaymentGroupForPaymentFile(Long paymentGroupId) {
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());
        var resultDto = repository.calculatePaymentGroupForPaymentFile(paymentGroupId, systemTypeResult.id());
        var result = new CalculatePaymentGroupForPaymentFileResult();
        result.setCount(resultDto.count());
        result.setSumAmount(resultDto.sumAmount());
        result.setCalculatePaymentGroupPersianDate(PersianDateUtils.convertToShamsi(LocalDateTime.now()));
        return result;
    }

    public abstract SystemTypeEnum getSystemType();

}
