package ir.tamin.finance.payment.repository.payment.group;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.dto.alphabet.AlphabetResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationByPeopleResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationWithAlphabetResult;
import ir.tamin.finance.payment.dto.payment.calculate.CalculatePaymentGroupDTO;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

import java.util.List;

public interface CalculatePaymentGroupRepository {
    List<CalculatePaymentGroupDTO> calculateByBank(BooleanExpression predicate, SystemTypeEnum systemTypeEnum, boolean branchSelected);

    CalculatePaymentGroupDTO calculate(BooleanExpression predicate, SystemTypeEnum systemTypeDto, boolean branchSelected);

    List<CalculatePaymentGroupDTO> calculateBySubSystemType(BooleanExpression predicate, SystemTypeEnum systemTypeDto, boolean branchSelected);

    List<CalculatePaymentGroupDTO> calculateByAlphabet(BooleanExpression predicate, SystemTypeEnum systemType, boolean branchSelected);

    List<PaymentCalculationResult> getPaymentsByBankAndProvince(BooleanExpression predicate, SystemTypeEnum systemType, boolean branchSelected);

    List<PaymentCalculationResult> getPaymentsByBankAndBranch(BooleanExpression predicate, SystemTypeEnum systemType, boolean branchSelected);

    List<PaymentCalculationWithAlphabetResult> getPaymentsByBankAndBranchAndAlphabet(BooleanExpression predicate,
                                                                                     SystemTypeEnum systemType,
                                                                                     List<AlphabetResult> alphabets,
                                                                                     boolean branchSelected);

    List<PaymentCalculationWithAlphabetResult> getPaymentsByBankAndProvinceAndAlphabet(BooleanExpression predicate,
                                                                                       SystemTypeEnum systemType,
                                                                                       List<AlphabetResult> alphabets,
                                                                                       boolean branchSelected);

    List<PaymentCalculationByPeopleResult> getPaymentsByPeople(BooleanExpression predicate,
                                                               SystemTypeEnum systemType,
                                                               boolean branchSelected);

}
