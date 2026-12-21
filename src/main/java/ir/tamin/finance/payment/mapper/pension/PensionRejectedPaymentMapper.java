package ir.tamin.finance.payment.mapper.pension;

import ir.tamin.finance.payment.dto.RejectedReasonTypeResult;
import ir.tamin.finance.payment.dto.payment.NationalityResult;
import ir.tamin.finance.payment.dto.payment.RejectTypeResult;
import ir.tamin.finance.payment.dto.rejectedpayment.PensionRejectedPaymentDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.PensionRejectedPaymentResult;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.RejectReasonType;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.abstraction.RejectedPaymentMapper;
import ir.tamin.finance.payment.service.BankRejectedReasonTypeService;
import ir.tamin.finance.payment.service.NationalityService;
import ir.tamin.finance.payment.service.RejectedTypeWrapperService;
import org.mapstruct.Mapper;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class PensionRejectedPaymentMapper implements RejectedPaymentMapper<PensionRejectedPaymentDTO, PensionRejectedPaymentResult> {

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }

    @Autowired
    private RejectedTypeWrapperService rejectedTypeWrapperService;

    @Autowired
    private BankRejectedReasonTypeService rejectedReasonType;

    @Autowired
    private NationalityService nationalityService;

    public RejectTypeResult toRejectType(RejectType rejectType) {
        return rejectedTypeWrapperService.get(rejectType);
    }

    public RejectedReasonTypeResult toRejectedReasonType(RejectReasonType rejectReasonType) {
        return this.rejectedReasonType.get(rejectReasonType);
    }

    public NationalityResult toNationality(String nationality) {
        return nationalityService.get(nationality);
    }
}
