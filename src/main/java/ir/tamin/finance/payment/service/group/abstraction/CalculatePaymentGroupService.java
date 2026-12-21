package ir.tamin.finance.payment.service.group.abstraction;

import ir.tamin.finance.payment.dto.createlist.CreatePaymentListResult;
import ir.tamin.finance.payment.dto.createlist.PaymentGroupCreateCommand;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentByAlphabetResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentByBankResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentBySubTypeResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationByPeopleResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationWithAlphabetResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

import java.util.List;

public interface CalculatePaymentGroupService<C extends PaymentGroupCreateCommand> {

    CreatePaymentListResult calculate(C command, Integer systemTypeId);

    List<CalculatePaymentByBankResult> calculateByBanks(C command, Integer systemTypeId);

    List<CalculatePaymentBySubTypeResult> calculateBySubTypes(C command, Integer systemTypeId);

    List<CalculatePaymentByAlphabetResult> calculateByAlphabets(C command, Integer systemTypeId);

    SystemTypeEnum getSystemType();

    List<PaymentCalculationResult> calculateByBankAndProvince(C command);

    List<PaymentCalculationResult> calculateByBankAndBranch(C command);

    List<PaymentCalculationWithAlphabetResult> calculateByBankAndBranchAndAlphabet(C command);

    List<PaymentCalculationWithAlphabetResult> calculateByBankAndProvinceAndAlphabet(C command);

    List<PaymentCalculationByPeopleResult> calculateByPeople(C command);
}
