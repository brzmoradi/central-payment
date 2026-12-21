package ir.tamin.finance.payment.service.report.abstractions.impl;

import ir.tamin.finance.payment.dto.report.csv.IssuanceCustomerClubPaymentReportCsvDTO;
import ir.tamin.finance.payment.dto.report.csv.IssuancePensionPaymentReportCsvDTO;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.report.abstractions.AbstractGenericReporter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class IssuanceCustomerClubPaymentGroupDetailReport extends AbstractGenericReporter<PensionPaymentEntity, IssuanceCustomerClubPaymentReportCsvDTO> {


    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }

    @Override
    public Function<PensionPaymentEntity, IssuanceCustomerClubPaymentReportCsvDTO> getMapper() {
        return null;
    }

    @Override
    public Class<IssuanceCustomerClubPaymentReportCsvDTO> getTargetClass() {
        return IssuanceCustomerClubPaymentReportCsvDTO.class;
    }

}
