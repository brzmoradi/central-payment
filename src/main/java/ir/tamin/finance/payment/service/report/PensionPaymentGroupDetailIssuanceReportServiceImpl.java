package ir.tamin.finance.payment.service.report;

import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.dto.report.csv.IssuancePensionPaymentReportCsvDTO;
import ir.tamin.finance.payment.entity.report.TemporaryPensionPaymentReportEntity;
import ir.tamin.finance.payment.mapper.report.PensionPaymentIssuanceReportMapper;
import ir.tamin.finance.payment.repository.report.PensionIssuanceReportRepository;
import ir.tamin.finance.payment.repository.report.TemporaryPensionPaymentReportRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.report.abstractions.impl.IssuancePensionPaymentGroupDetailReport;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class PensionPaymentGroupDetailIssuanceReportServiceImpl implements PensionPaymentGroupDetailIssuanceReportService {
    private final IssuancePensionPaymentGroupDetailReport report;
    private final PensionPaymentIssuanceReportMapper mapper;
    private final PaymentGroupService paymentGroupService;

    private final PensionIssuanceReportRepository pensionIssuanceReportRepository;
    private final TemporaryPensionPaymentReportRepository temporaryPensionPaymentReportRepository;


    @Override
    @Transactional
    public byte[] getPaymentGroupDetailReport(Long paymentGroupId) {
        PaymentGroupResult paymentGroup = paymentGroupService.getPaymentGroupById(paymentGroupId);
        pensionIssuanceReportRepository.insertDataInTemporaryReport(paymentGroup.getId());

        try (Stream<TemporaryPensionPaymentReportEntity> streamReport = temporaryPensionPaymentReportRepository.getAll()) {
            return report.generateCsv(streamReport
                            .map(mapper::map)
                            .iterator(),
                    "reportFile-pension-" + paymentGroupId,
                    ',',
                    IssuancePensionPaymentReportCsvDTO::getAmount
            );
        }
    }
}
