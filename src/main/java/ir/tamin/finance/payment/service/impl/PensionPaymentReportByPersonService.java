package ir.tamin.finance.payment.service.impl;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentReportByPersonCommand;
import ir.tamin.finance.payment.dto.payment.PensionPaymentReportByPersonResult;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.payment.report.PaymentRepositoryStrategy;
import ir.tamin.finance.payment.service.PaymentReportByPersonService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.TemporaryBranchService;
import ir.tamin.finance.payment.service.predicate.resolver.paymentreportbyPerson.PensionPaymentReportByPersonPredicateResolver;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class PensionPaymentReportByPersonService implements PaymentReportByPersonService<PensionPaymentReportByPersonCommand, PensionPaymentReportByPersonResult> {

    private final SystemTypeService systemTypeService;
    private final PensionPaymentReportByPersonPredicateResolver pensionPaymentReportByPersonPredicateResolver;
    private final TemporaryBranchService temporaryBranchService;
    private final PaymentRepositoryStrategy<PensionPaymentEntity> paymentRepositoryStrategy;

    @Transactional
    @Override
    public PagedResult<PensionPaymentReportByPersonResult> getReport(PensionPaymentReportByPersonCommand command, PageRequest pageRequest) {
        var systemType = systemTypeService.getSystemTypeByType(getSystemType());
        BooleanExpression predicate = pensionPaymentReportByPersonPredicateResolver.toPredicate(command, systemType.id());
        initializeTempBranchesIfNeeded(command.getBranchIds());
        var repository = paymentRepositoryStrategy.getPaymentReportByPersonRepository(systemType.systemType());
        var result = repository.searchPaymentsByPerson(predicate, pageRequest, PensionPaymentReportByPersonResult.class);

        return PagedResult.create(result);
    }

    private void initializeTempBranchesIfNeeded(List<Integer> branchIds) {
        if (Objects.nonNull(branchIds) && !branchIds.isEmpty()) {
            temporaryBranchService.initiate(branchIds);
        }
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }

}
