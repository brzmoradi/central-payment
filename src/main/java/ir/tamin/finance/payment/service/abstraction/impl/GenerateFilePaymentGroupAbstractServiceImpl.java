package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.service.abstraction.PaymentGroupExportAbstractService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.abstraction.GenerateFilePaymentGroupAbstractService;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public abstract class GenerateFilePaymentGroupAbstractServiceImpl implements GenerateFilePaymentGroupAbstractService {

    private final PaymentGroupService paymentGroupService;
    private final PaymentGroupExportAbstractService paymentGroupExportService;

    @Override
    public void control(Long paymentGroupId, FileTypeEnum exportFileStrategy) {
        if (exportFileStrategy == null || !exportFileStrategy.getType().equals(FileTypeEnum.Type.CONTROL)) {
            throw new BadRequestException("file.type.not.control");
        }
        var paymentGroup = paymentGroupService.getPaymentGroupById(paymentGroupId);

        if (!paymentGroup.getSystem().systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }

        paymentGroupExportService.exportAllSupportedFiles(paymentGroup, exportFileStrategy);

    }

    @Override
    public void payment(Long paymentGroupId, FileTypeEnum exportFileStrategy) {
        if (exportFileStrategy == null || !exportFileStrategy.getType().equals(FileTypeEnum.Type.PAYMENT)) {
            throw new BadRequestException("file.type.not.payment");
        }
        var paymentGroup = paymentGroupService.getPaymentGroupById(paymentGroupId);

        if (!paymentGroup.getLastStatusEnum().equals(PaymentGroupStatus.CHEQUE_ISSUE)) {
            throw new BadRequestException("payment.group.status.not.cheque.issue");
        }
        paymentGroupExportService.exportAllSupportedFiles(paymentGroup, exportFileStrategy);
    }

    public abstract SystemTypeEnum getSystemType();

}
