package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.dto.payment.PaymentReferencedCommand;
import ir.tamin.finance.payment.entity.ReferencedPaymentEntity;
import ir.tamin.finance.payment.mapper.BranchMapper;
import ir.tamin.finance.payment.service.BankService;
import ir.tamin.finance.payment.service.BranchService;
import ir.tamin.finance.payment.service.PaymentValidatorService;
import ir.tamin.finance.payment.service.SubSystemTypeService;
import ir.tamin.finance.payment.service.SystemTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentValidatorServiceImpl implements PaymentValidatorService {

    private final BankService bankService;
    private final SubSystemTypeService subSystemTypeService;
    private final SystemTypeService systemTypeService;
    private final BranchService branchService;
    private final BranchMapper branchMapper;

    @Override
    public ReferencedPaymentEntity getAndValidateReferenced(PaymentReferencedCommand paymentCommand) {
        var bankResult = bankService.findBankEntityByCode(paymentCommand.getBankCode());
        var referencedEntity = new ReferencedPaymentEntity();
        if (bankResult != null) {
            referencedEntity.setBank(bankResult);
        }
        var subSystemTypeResult = subSystemTypeService.getSubSystemTypeEntityByCode(paymentCommand.getSubSystemCode());
        var systemTypeResult = systemTypeService.getSystemTypeEntityByCode(paymentCommand.getSystemCode());
        referencedEntity.setSystem(systemTypeResult);
        referencedEntity.setSubSystem(subSystemTypeResult);
        if (paymentCommand.getBranchCode() != null) {
            referencedEntity.setBranch(branchMapper.toBranchEntity(branchService.findBranchByCode(paymentCommand.getBranchCode())));
        }
        return referencedEntity;
    }
}
