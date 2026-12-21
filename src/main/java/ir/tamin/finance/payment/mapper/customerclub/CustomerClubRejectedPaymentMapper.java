package ir.tamin.finance.payment.mapper.customerclub;

import ir.tamin.finance.payment.dto.RejectPhaseResult;
import ir.tamin.finance.payment.dto.RejectedReasonTypeResult;
import ir.tamin.finance.payment.dto.payment.NationalityResult;
import ir.tamin.finance.payment.dto.payment.RejectTypeResult;
import ir.tamin.finance.payment.dto.rejectedpayment.CustomerClubRejectedPaymentDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.CustomerClubRejectedPaymentResult;
import ir.tamin.finance.payment.enums.ReturnStage;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.RejectReasonType;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.abstraction.RejectedPaymentMapper;
import ir.tamin.finance.payment.service.BankRejectedReasonTypeService;
import ir.tamin.finance.payment.service.NationalityService;
import ir.tamin.finance.payment.service.RejectedPhaseWrapperService;
import ir.tamin.finance.payment.service.RejectedTypeWrapperService;
import org.mapstruct.Mapper;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class CustomerClubRejectedPaymentMapper implements RejectedPaymentMapper<CustomerClubRejectedPaymentDTO, CustomerClubRejectedPaymentResult> {

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }

    @Autowired
    private RejectedTypeWrapperService rejectedTypeWrapperService;

    @Autowired
    private BankRejectedReasonTypeService rejectedReasonTypeService;

    @Autowired
    private RejectedPhaseWrapperService rejectedPhaseWrapperService;

    @Autowired
    private NationalityService nationalityService;

    public RejectTypeResult toRejectType(RejectType rejectType) {
        return rejectedTypeWrapperService.get(rejectType);
    }

    public RejectedReasonTypeResult toRejectedReasonType(RejectReasonType rejectReasonType) {
        return this.rejectedReasonTypeService.get(rejectReasonType);
    }

    public NationalityResult toNationality(String nationality) {
        return nationalityService.get(nationality);
    }

    public RejectPhaseResult toRejectedPhase(ReturnStage returnStage) {
        return rejectedPhaseWrapperService.get(returnStage);
    }
}
