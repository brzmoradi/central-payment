package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.branch.BranchGetAllResult;
import ir.tamin.finance.payment.dto.payment.NationalityResult;
import ir.tamin.finance.payment.dto.payment.PaymentCommand;
import ir.tamin.finance.payment.dto.payment.PaymentSourceResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentCommand;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.AccountType;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.service.AccountTypeWrapperService;
import ir.tamin.finance.payment.service.BranchService;
import ir.tamin.finance.payment.service.NationalityService;
import ir.tamin.finance.payment.service.PaymentSourceService;
import ir.tamin.finance.payment.service.PaymentStatusWrapperService;
import ir.tamin.finance.payment.util.PersianDateConverter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@Mapper(componentModel = "spring")
public abstract class PensionPaymentMapper {

    @Autowired
    private AccountTypeWrapperService accountTypeWrapperService;
    @Autowired
    private PaymentStatusWrapperService paymentStatusWrapperService;
    @Autowired
    private BranchService branchService;
    @Autowired
    private NationalityService nationalityService;

    @Autowired
    private PaymentSourceService paymentSourceService;

    @Mapping(target = "periodPersianMonthDate", expression = "java(resolvePeriodPersianMonthDate(command))")
    public abstract PensionPaymentEntity toEntity(PensionPaymentCommand command);

    @Mapping(target = "bank", source = "pensionPaymentEntity.referencedPayment.bank")
    @Mapping(target = "system", source = "pensionPaymentEntity.referencedPayment.system")
    @Mapping(target = "subSystem", source = "pensionPaymentEntity.referencedPayment.subSystem")
    @Mapping(target = "branch", source = "referencedPayment.branch.code")
    public abstract PensionPaymentResult toResult(PensionPaymentEntity pensionPaymentEntity);


    public String toAccountType(AccountType accountType) {
        if (accountType == null) {
            return null;
        }
        return accountTypeWrapperService.get(accountType).title();
    }

    public String toLastStatus(PaymentStatus lastStatus) {
        return paymentStatusWrapperService.get(lastStatus).title();
    }

    public BranchGetAllResult toBranch(String branchCode) {
        return branchService.findBranchByCode(branchCode);
    }

    public PaymentSourceResult paymentSource(PaymentSourceEnum paymentSource) {
        return paymentSourceService.get(paymentSource);
    }

    public NationalityResult toNationality(String nationality) {
        return nationalityService.get(nationality);
    }

    public PaymentSourceEnum paymentSource(Integer paymentSource) {
        return PaymentSourceEnum.find(paymentSource);
    }

    protected Integer resolvePeriodPersianMonthDate(PaymentCommand paymentCommand) {
        return Optional
                .ofNullable(paymentCommand.getPeriodPersianMonthDate())
                .orElse(PersianDateConverter.toMonthDate(paymentCommand.getEffectivePersianDate()));
    }
}
