package ir.tamin.finance.payment.repository.payment.report;

import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.PaymentTypeNotSupportedException;
import ir.tamin.finance.payment.repository.payment.report.branchespayments.BranchesPaymentsRepository;
import ir.tamin.finance.payment.repository.payment.report.paymentreportbyperson.PaymentReportByPersonRepository;
import ir.tamin.finance.payment.repository.payment.report.provincespayments.ProvincesPaymentsRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class PaymentRepositoryStrategy<E extends PaymentEntity> {
    private final ProvincesPaymentsRepository<E> provincesPaymentsRepository;
    private final BranchesPaymentsRepository<E> branchesPaymentsRepository;
    private final Map<SystemTypeEnum, ProvincesPaymentsRepository<E>> provincesPaymentsRepositoryMap;
    private final Map<SystemTypeEnum, BranchesPaymentsRepository<E>> branchesPaymentsRepositoryMap;

    private final Map<SystemTypeEnum, PaymentReportByPersonRepository> paymentReportByPersonRepositoryMap;

    public PaymentRepositoryStrategy(ProvincesPaymentsRepository<E> provincesPaymentsRepository,
                                     BranchesPaymentsRepository<E> branchesPaymentsRepository,
                                     List<ProvincesPaymentsRepository<E>> provincesPaymentsRepositories,
                                     List<BranchesPaymentsRepository<E>> branchesPaymentsRepositories,
                                     List<PaymentReportByPersonRepository> paymentReportByPersonRepositories

    ) {
        this.provincesPaymentsRepository = provincesPaymentsRepository;
        this.branchesPaymentsRepository = branchesPaymentsRepository;

        this.provincesPaymentsRepositoryMap =
                provincesPaymentsRepositories.stream().collect(Collectors.toMap(ProvincesPaymentsRepository::getSystemType, Function.identity()));
        this.branchesPaymentsRepositoryMap =
                branchesPaymentsRepositories.stream().collect(Collectors.toMap(BranchesPaymentsRepository::getSystemType, Function.identity()));
        this.paymentReportByPersonRepositoryMap =
                paymentReportByPersonRepositories.stream().collect(Collectors.toMap(PaymentReportByPersonRepository::getSystemType, Function.identity()));
    }

    public ProvincesPaymentsRepository<E> getProvincesPaymentsRepository(Optional<SystemTypeEnum> systemTypeOpt) {
        return systemTypeOpt.map(provincesPaymentsRepositoryMap::get)
                .orElse(provincesPaymentsRepository);
    }

    public BranchesPaymentsRepository<E> getBranchesPaymentsRepository(Optional<SystemTypeEnum> systemTypeOpt) {
        return systemTypeOpt.map(branchesPaymentsRepositoryMap::get)
                .orElse(branchesPaymentsRepository);
    }

    public PaymentReportByPersonRepository getPaymentReportByPersonRepository(SystemTypeEnum systemType) {
        var repository = paymentReportByPersonRepositoryMap.get(systemType);
        if (Objects.isNull(repository)) {
            throw new PaymentTypeNotSupportedException();
        }
        return repository;

    }
}
