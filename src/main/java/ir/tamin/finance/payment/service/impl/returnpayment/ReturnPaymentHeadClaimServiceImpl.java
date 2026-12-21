package ir.tamin.finance.payment.service.impl.returnpayment;

import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadClaimResult;
import ir.tamin.finance.payment.entity.ReturnPaymentHeadEntity;
import ir.tamin.finance.payment.enums.ReturnStatus;
import ir.tamin.finance.payment.mapper.returnpayment.ReturnPaymentHeadMapper;
import ir.tamin.finance.payment.repository.ReturnPaymentHeadRepository;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentHeadClaimService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class ReturnPaymentHeadClaimServiceImpl implements ReturnPaymentHeadClaimService {

    private final ReturnPaymentHeadRepository returnPaymentHeadRepository;
    private final ReturnPaymentHeadMapper mapper;


    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public ReturnPaymentHeadClaimResult claimReturnPaymentHeadId() {
        ReturnPaymentHeadEntity returnPaymentHeadEntity = returnPaymentHeadRepository.findHeadForUpdate(ReturnStatus.INIT.name());
        if (returnPaymentHeadEntity == null) {
            return null;
        }
        returnPaymentHeadEntity.setReturnStatus(ReturnStatus.PROCESSING);
        returnPaymentHeadEntity.setProcessingStartedAt(LocalDateTime.now());
        returnPaymentHeadRepository.save(returnPaymentHeadEntity);
        return mapper.toClaimResult(returnPaymentHeadEntity);
    }
}
