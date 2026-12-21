package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadCreationCommand;
import ir.tamin.finance.payment.enums.ReturnType;
import ir.tamin.finance.payment.service.ReturnPaymentDetailHeadAllocatorService;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentDetailWithNoHeadService;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentHeadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReturnPaymentDetailHeadAllocatorServiceImpl implements ReturnPaymentDetailHeadAllocatorService {

    private final ReturnPaymentDetailWithNoHeadService returnPaymentDetailWithNoHeadService;
    private final ReturnPaymentHeadService returnPaymentHeadService;


    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void allocateHeadForReceivedPayments(Integer systemTypeId) {
        var result = returnPaymentDetailWithNoHeadService.getReturnPaymentDetailWithNotHead(systemTypeId);
        if (result.getTotalCount() == 0) {
            return;
        }

        var returnPaymentHeadResult = returnPaymentHeadService.create(ReturnPaymentHeadCreationCommand.builder()
                .returnType(ReturnType.RECEIVED)
                .countDetail((long) result.getTotalCount())
                .systemTypeId(systemTypeId)
                .build());

        int updatedCount = returnPaymentDetailWithNoHeadService.updateReturnPaymentDetail(returnPaymentHeadResult.getId(),
                systemTypeId,
                result.getMinId(),
                result.getMaxId());

        if (updatedCount != result.getTotalCount()) {
            throw new IllegalStateException("return.payment.detail.head.allocation.failed");
        }
    }
}
