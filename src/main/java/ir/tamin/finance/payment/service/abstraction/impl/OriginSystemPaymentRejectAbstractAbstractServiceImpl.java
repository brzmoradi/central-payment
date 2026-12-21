package ir.tamin.finance.payment.service.abstraction.impl;


import ir.tamin.finance.payment.dto.payment.PaymentSpecificDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.CreateRejectedPaymentResult;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCreationCommand;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentResult;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.repository.payment.PaymentSpecificReferenceGetRepository;
import ir.tamin.finance.payment.service.RejectedPaymentService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.OriginSystemPaymentRejectAbstractService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class OriginSystemPaymentRejectAbstractAbstractServiceImpl implements OriginSystemPaymentRejectAbstractService {

    private final RejectedPaymentService<? extends RejectedPaymentResult> rejectedPaymentService;
    private final PaymentSpecificReferenceGetRepository paymentSpecificReferenceGetRepository;
    private final SystemTypeService systemTypeService;

    public abstract SystemTypeEnum getSystemType();


    @Override
    public CreateRejectedPaymentResult rejectedFromOriginSystem(String referenceId, String systemTypeCode, String description) {
        var systemTypeResult = systemTypeService.getSystemTypeByCode(systemTypeCode);
        if (systemTypeResult.systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }
        PaymentSpecificDTO paymentSpecificReference = paymentSpecificReferenceGetRepository.getPaymentSpecificByReferenceIdAndSystemTypeId(referenceId, systemTypeResult.id());
        return rejectedPaymentService.createRejectedPayment(RejectedPaymentCreationCommand.builder()
                .systemTypeId(paymentSpecificReference.systemTypeId())
                .rejectType(RejectType.ORIGIN_SYSTEM)
                .paymentId(paymentSpecificReference.paymentId())
                .description(description)
                .paymentGroupId(paymentSpecificReference.paymentGroupId())
                .build());
    }
}
