package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.branch.BranchGetAllResult;
import ir.tamin.finance.payment.dto.payment.NationalityResult;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.AccountType;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.service.AccountTypeWrapperService;
import ir.tamin.finance.payment.service.BranchService;
import ir.tamin.finance.payment.service.NationalityService;
import ir.tamin.finance.payment.service.PaymentStatusWrapperService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class PaymentMapper {

    @Autowired
    private AccountTypeWrapperService accountTypeWrapperService;
    @Autowired
    private PaymentStatusWrapperService paymentStatusWrapperService;
    @Autowired
    private BranchService branchService;
    @Autowired
    private NationalityService nationalityService;


    @Mapping(target = "bank", source = "referencedPayment.bank")
    @Mapping(target = "system", source = "referencedPayment.system")
    @Mapping(target = "subSystem", source = "referencedPayment.subSystem")
    @Mapping(target = "branch", source = "referencedPayment.branch.code")
    @Mapping(target = "lastStatusEnum", source = "lastStatus")
    public abstract PaymentResult toResult(PaymentEntity paymentEntity);

    public String toAccountType(AccountType accountType) {
        return accountTypeWrapperService.get(accountType).title();
    }

    public String toLastStatus(PaymentStatus lastStatus) {
        return paymentStatusWrapperService.get(lastStatus).title();
    }

    public BranchGetAllResult toBranch(String branchCode) {
        return branchService.findBranchByCode(branchCode);
    }

    public NationalityResult toNationality(String nationality) {
        return nationalityService.get(nationality);
    }

}
