package ir.tamin.finance.payment.repository.payment.group;

import com.querydsl.core.Tuple;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.alphabet.AlphabetResult;
import ir.tamin.finance.payment.dto.createlist.AggregateCalculateResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationByPeopleResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationWithAlphabetResult;
import ir.tamin.finance.payment.dto.payment.calculate.CalculatePaymentGroupDTO;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.TemporaryBranchRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Slf4j
@RequiredArgsConstructor
public class CalculatePaymentGroupRepositoryImpl<E extends PaymentEntity> implements CalculatePaymentGroupRepository {

    private final QuerydslAggregationCalculateExecutor aggregationCalculateExecutor;
    private final TemporaryBranchRepository temporaryBranchRepository;
    private final PaymentTableResolverProcessor<E> resolverProcessor;
    private final JPAQueryFactory queryFactory;

    @Override
    public List<CalculatePaymentGroupDTO> calculateByBank(BooleanExpression predicate, SystemTypeEnum systemType, boolean branchSelected) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(systemType);

        var finalPredicate = paymentTable.paymentGroupDetailId().isNull()
                .and(paymentTable.lastStatus().eq(PaymentStatus.INIT))
                .and(predicate);

        if (branchSelected) {
            finalPredicate = finalPredicate.and(temporaryBranchRepository.selectedBranches(paymentTable.superPaymentTable()));
        }

        List<AggregateCalculateResult<Integer>> results =
                aggregationCalculateExecutor.aggregateCalculate(
                        paymentTable.bankId(),
                        paymentTable.amount(),
                        paymentTable.id(),
                        paymentTable.table(),
                        finalPredicate
                );

        return results.stream()
                .map(r -> new CalculatePaymentGroupDTO(
                        r.key(),
                        r.count(),
                        r.sum()
                ))
                .toList();
    }


    @Override
    public CalculatePaymentGroupDTO calculate(BooleanExpression predicate, SystemTypeEnum systemType, boolean branchSelected) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(systemType);


        var finalPredicate = paymentTable.paymentGroupDetailId().isNull()
                .and(paymentTable.lastStatus().eq(PaymentStatus.INIT))
                .and(predicate);

        JPAQuery<Tuple> query = aggregationCalculateExecutor
                .getQueryFactory()
                .select(
                        paymentTable.id().count(),
                        paymentTable.amount().sum().coalesce(0L)
                ).from(paymentTable.table())
                .leftJoin(paymentTable.paymentGroupDetail())
                .on(paymentTable.id().eq(paymentTable.paymentGroupDetailId()))
                .where(finalPredicate);
        if (branchSelected) {
            query.where(temporaryBranchRepository.selectedBranches(paymentTable.superPaymentTable()));
        }
        Tuple tuple = query.fetchOne();

        return toResponseCalculated(tuple);
    }

    @Override
    public List<CalculatePaymentGroupDTO> calculateBySubSystemType(BooleanExpression predicate, SystemTypeEnum systemType, boolean branchSelected) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(systemType);

        var finalPredicate = paymentTable.paymentGroupDetailId().isNull()
                .and(paymentTable.lastStatus().eq(PaymentStatus.INIT))
                .and(predicate);

        if (branchSelected){
            finalPredicate = finalPredicate.and(temporaryBranchRepository.selectedBranches(paymentTable.superPaymentTable()));
        }

        List<AggregateCalculateResult<Integer>> results =
                aggregationCalculateExecutor.aggregateCalculate(
                        paymentTable.subSystemTypeId(),
                        paymentTable.amount(),
                        paymentTable.id(),
                        paymentTable.table(),
                        finalPredicate
                );

        return results.stream()
                .map(r -> new CalculatePaymentGroupDTO(
                        r.key(),
                        r.count(),
                        r.sum()
                ))
                .toList();
    }


    @Override
    public List<CalculatePaymentGroupDTO> calculateByAlphabet(BooleanExpression predicate, SystemTypeEnum systemType, boolean branchSelected) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(systemType);
        var finalPredicate = paymentTable.paymentGroupDetailId().isNull()
                .and(predicate)
                .and(temporaryBranchRepository.selectedBranches(paymentTable.superPaymentTable()));

        List<AggregateCalculateResult<Integer>> results =
                aggregationCalculateExecutor.aggregateCalculate(
                        paymentTable.alphabetCode(),
                        paymentTable.amount(),
                        paymentTable.id(),
                        paymentTable.table(),
                        finalPredicate
                );

        return results.stream()
                .map(r -> new CalculatePaymentGroupDTO(
                        r.key(),
                        r.count(),
                        r.sum()
                ))
                .toList();
    }

    @Override
    public List<PaymentCalculationResult> getPaymentsByBankAndProvince(BooleanExpression predicate, SystemTypeEnum systemType, boolean branchSelected) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(systemType);
        predicate = paymentTable.paymentGroupDetailId().isNull()
                .and(predicate)
                .and(temporaryBranchRepository.selectedBranches(paymentTable.superPaymentTable()));
        if (branchSelected) {
            predicate = predicate.and(temporaryBranchRepository.selectedBranches(paymentTable.superPaymentTable()));
        }

        var tupleList = aggregationCalculateExecutor.aggregateCalculationBySumAndCount(
                List.of(paymentTable.bank().title, paymentTable.province().name),
                paymentTable.amount(),
                paymentTable.id(),
                paymentTable.table(),
                predicate
        );


        return tupleList.stream()
                .map(tuple -> new PaymentCalculationResult(
                                tuple.get(paymentTable.id().count()),
                                tuple.get(paymentTable.amount().sum().coalesce(0L)),
                                tuple.get(paymentTable.bank().title),
                                tuple.get(paymentTable.province().name)
                        )
                ).toList();
    }

    @Override
    public List<PaymentCalculationResult> getPaymentsByBankAndBranch(BooleanExpression predicate, SystemTypeEnum systemType, boolean branchSelected) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(systemType);
        predicate = paymentTable.paymentGroupDetailId().isNull()
                .and(predicate)
                .and(temporaryBranchRepository.selectedBranches(paymentTable.superPaymentTable()));

        var tupleList = aggregationCalculateExecutor.aggregateCalculationBySumAndCount(
                List.of(paymentTable.bank().title, paymentTable.branch().name),
                paymentTable.amount(),
                paymentTable.id(),
                paymentTable.table(),
                predicate
        );


        return tupleList.stream()
                .map(tuple -> new PaymentCalculationResult(
                                tuple.get(paymentTable.id().count()),
                                tuple.get(paymentTable.amount().sum().coalesce(0L)),
                                tuple.get(paymentTable.bank().title),
                                tuple.get(paymentTable.branch().name)
                        )
                ).toList();
    }

    @Override
    public List<PaymentCalculationWithAlphabetResult> getPaymentsByBankAndBranchAndAlphabet(BooleanExpression predicate,
                                                                                            SystemTypeEnum systemType,
                                                                                            List<AlphabetResult> alphabetResults
            , boolean branchSelected
    ) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(systemType);
        predicate = paymentTable.paymentGroupDetailId().isNull()
                .and(predicate)
                .and(temporaryBranchRepository.selectedBranches(paymentTable.superPaymentTable()));

        var tupleList = aggregationCalculateExecutor.aggregateCalculationBySumAndCount(
                List.of(paymentTable.bank().title, paymentTable.branch().name, paymentTable.alphabetCode()),
                paymentTable.amount(),
                paymentTable.id(),
                paymentTable.table(),
                predicate
        );

        Map<Integer, String> alphabetMap = alphabetResults.stream()
                .collect(Collectors.toMap(AlphabetResult::alphabetCode, AlphabetResult::alphabetLetter, (a, b) -> a));

        return tupleList.stream()
                .map(tuple -> {
                    var letter = alphabetMap.get(tuple.get(paymentTable.alphabetCode()));
                    return new PaymentCalculationWithAlphabetResult(
                            tuple.get(paymentTable.id().count()),
                            tuple.get(paymentTable.amount().sum().coalesce(0L)),
                            tuple.get(paymentTable.bank().title),
                            tuple.get(paymentTable.branch().name),
                            letter
                    );
                }).toList();
    }

    @Override
    public List<PaymentCalculationWithAlphabetResult> getPaymentsByBankAndProvinceAndAlphabet(BooleanExpression predicate,
                                                                                              SystemTypeEnum systemType,
                                                                                              List<AlphabetResult> alphabets
            , boolean branchSelected) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(systemType);
        predicate = paymentTable.paymentGroupDetailId().isNull()
                .and(predicate)
                .and(temporaryBranchRepository.selectedBranches(paymentTable.superPaymentTable()));

        var tupleList = aggregationCalculateExecutor.aggregateCalculationBySumAndCount(
                List.of(paymentTable.bank().title, paymentTable.province().name, paymentTable.alphabetCode()),
                paymentTable.amount(),
                paymentTable.id(),
                paymentTable.table(),
                predicate
        );

        Map<Integer, String> alphabetMap = alphabets.stream()
                .collect(Collectors.toMap(AlphabetResult::alphabetCode, AlphabetResult::alphabetLetter, (a, b) -> a));

        return tupleList.stream()
                .map(tuple -> {
                    var letter = alphabetMap.get(tuple.get(paymentTable.alphabetCode()));
                    return new PaymentCalculationWithAlphabetResult(
                            tuple.get(paymentTable.id().count()),
                            tuple.get(paymentTable.amount().sum().coalesce(0L)),
                            tuple.get(paymentTable.bank().title),
                            tuple.get(paymentTable.province().name),
                            letter
                    );
                }).toList();
    }

    @Override
    public List<PaymentCalculationByPeopleResult> getPaymentsByPeople(BooleanExpression predicate, SystemTypeEnum systemType
            , boolean branchSelected) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(systemType);
        predicate = paymentTable.paymentGroupDetailId().isNull()
                .and(predicate)
                .and(temporaryBranchRepository.selectedBranches(paymentTable.superPaymentTable()));

        return queryFactory
                .select(Projections.constructor(PaymentCalculationByPeopleResult.class,
                                paymentTable.firstName(),
                                paymentTable.lastName(),
                                paymentTable.nationalCode(),
                                paymentTable.bank().title,
                                paymentTable.amount()
                        )
                )
                .from(paymentTable.table())
                .leftJoin(QPaymentGroupDetailEntity.paymentGroupDetailEntity)
                .on(QPaymentGroupDetailEntity.paymentGroupDetailEntity.id.eq(paymentTable.id()))
                .where(predicate)
                .fetch();
    }

    private CalculatePaymentGroupDTO toResponseCalculated(Tuple tuple) {
        if (tuple == null) {
            return new CalculatePaymentGroupDTO(0, 0L, 0L);
        }
        return new CalculatePaymentGroupDTO(0, tuple.get(0, Long.class), Optional.ofNullable(tuple.get(1, Long.class)).orElse(0L));
    }
}
