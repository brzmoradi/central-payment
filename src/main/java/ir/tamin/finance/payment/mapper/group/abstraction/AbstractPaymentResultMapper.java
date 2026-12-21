package ir.tamin.finance.payment.mapper.group.abstraction;

import ir.tamin.finance.payment.dto.alphabet.AlphabetResult;
import ir.tamin.finance.payment.dto.branch.BranchGetAllResult;
import ir.tamin.finance.payment.dto.payment.NationalityResult;
import ir.tamin.finance.payment.dto.payment.PaymentStatusWrapperResult;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.service.AccountTypeWrapperService;
import ir.tamin.finance.payment.service.AlphabetService;
import ir.tamin.finance.payment.service.BranchService;
import ir.tamin.finance.payment.service.NationalityService;
import ir.tamin.finance.payment.service.PaymentStatusWrapperService;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class AbstractPaymentResultMapper {

    @Autowired
    protected AccountTypeWrapperService accountTypeWrapperService;
    @Autowired
    protected PaymentStatusWrapperService paymentStatusWrapperService;
    @Autowired
    protected BranchService branchService;
    @Autowired
    protected NationalityService nationalityService;
    @Autowired
    protected AlphabetService alphabetService;


    protected BranchGetAllResult mapBranch(String code) {
        return branchService.findBranchByCode(code);
    }

    protected NationalityResult mapNationality(String code) {
        return nationalityService.get(code);
    }

    protected AlphabetResult mapAlphabet(Integer code) {
        return alphabetService.getAlphabetByCode(code);
    }

    protected PaymentStatusWrapperResult mapLastStatus(PaymentStatus paymentStatus) {
        return paymentStatusWrapperService.get(paymentStatus);
    }
}
