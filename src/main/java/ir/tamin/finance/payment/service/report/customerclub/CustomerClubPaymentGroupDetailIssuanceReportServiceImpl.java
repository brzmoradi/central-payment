package ir.tamin.finance.payment.service.report.customerclub;

import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.dto.report.csv.IssuanceCustomerClubPaymentReportCsvDTO;
import ir.tamin.finance.payment.entity.report.TemporaryCustomerClubPaymentReportEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.report.CustomerClubPaymentIssuanceReportMapper;
import ir.tamin.finance.payment.repository.report.customerclub.CustomerClubIssuanceReportRepository;
import ir.tamin.finance.payment.repository.report.customerclub.TemporaryCustomerClubPaymentReportRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.report.abstractions.impl.IssuanceCustomerClubPaymentGroupDetailReport;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class CustomerClubPaymentGroupDetailIssuanceReportServiceImpl implements CustomerClubPaymentGroupDetailIssuanceReportService {
    private final IssuanceCustomerClubPaymentGroupDetailReport report;
    private final CustomerClubPaymentIssuanceReportMapper mapper;
    private final PaymentGroupService paymentGroupService;

    private final CustomerClubIssuanceReportRepository customerClubIssuanceReportRepository;
    private final TemporaryCustomerClubPaymentReportRepository temporaryCustomerClubPaymentReportRepository;


    @Override
    @Transactional
    public byte[] getPaymentGroupDetailReport(Long paymentGroupId) {
        PaymentGroupResult paymentGroup = paymentGroupService.getPaymentGroupById(paymentGroupId);

        if (paymentGroup.getSystem().systemType() != SystemTypeEnum.CUSTOMER_CLUB){
            throw new IllegalArgumentException("payment.group.system.type.is.not.CUSTOMER_CLUB");
        }

        customerClubIssuanceReportRepository.insertDataInTemporaryReport(paymentGroup.getId());

        try (Stream<TemporaryCustomerClubPaymentReportEntity> streamReport = temporaryCustomerClubPaymentReportRepository.getAll()) {
            return report.generateCsv(streamReport
                            .map(mapper::map)
                            .iterator(),
                    "reportFile-customer-club-" + paymentGroupId,
                    ',',
                    IssuanceCustomerClubPaymentReportCsvDTO::getAmount
            );
        }
    }
}
