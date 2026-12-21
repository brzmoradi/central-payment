package ir.tamin.finance.payment.service.report.abstractions.impl;

import ir.tamin.finance.payment.dto.report.csv.PensionPaymentGroupDetailDTO;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.report.abstractions.AbstractGenericReporter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class PensionPaymentGroupDetailReport extends AbstractGenericReporter<PensionPaymentEntity, PensionPaymentGroupDetailDTO> {


    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }

    @Override
    public Function<PensionPaymentEntity, PensionPaymentGroupDetailDTO> getMapper() {
        return null;
    }

    @Override
    public Class<PensionPaymentGroupDetailDTO> getTargetClass() {
        return PensionPaymentGroupDetailDTO.class;
    }

}
