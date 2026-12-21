package ir.tamin.finance.payment.service.impl.returnpayment;

import ir.tamin.finance.payment.dto.returning.ReturnPaymentDetailWithNotHeadProjection;
import ir.tamin.finance.payment.enums.PublishStatus;
import ir.tamin.finance.payment.repository.ReturnPaymentDetailRepository;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentDetailWithNoHeadService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReturnPaymentDetailWithNoHeadServiceImpl implements ReturnPaymentDetailWithNoHeadService {

    private final ReturnPaymentDetailRepository repository;

    @Value("${return-payment.received-payments.fetch-size:100}")
    private Integer fetchSize;

    @Override
    public ReturnPaymentDetailWithNotHeadProjection getReturnPaymentDetailWithNotHead(Integer systemTypeId) {
        return repository.calculatingReturnPaymentDetailWithNoHead(systemTypeId, fetchSize);
    }

    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public int updateReturnPaymentDetail(Long headId,
                                         Integer systemTypeId,
                                         Long minId,
                                         Long maxId) {
        return repository.updatePayloadAndHeadForReceivedPayments(headId, PublishStatus.PENDING.getValue(), systemTypeId, minId, maxId);
    }
}
