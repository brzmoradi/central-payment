package ir.tamin.finance.payment.service.impl.returnpayment;

import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentRecoveryService;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class ReturnPaymentRecoveryServiceImpl implements ReturnPaymentRecoveryService {

    private final EntityManager entityManager;

    @Transactional
    @Override
    public Integer recoverStuckHeads() {
        return entityManager.createNativeQuery("""
                    UPDATE TB_RETURN_PAYMENT_HEAD
                    SET return_status = 'PENDING',
                        processing_started_at = NULL
                    WHERE return_status = 'PROCESSING'
                      AND processing_started_at <
                          CURRENT_TIMESTAMP - INTERVAL '90' MINUTE
                """).executeUpdate();
    }

    @Transactional
    @Override
    public Integer recoverStuckDetails() {
        return entityManager.createNativeQuery("""
                    UPDATE TB_RETURN_PAYMENT_HEAD
                    SET return_status = 'PENDING',
                        processing_started_at = NULL
                    WHERE return_status = 'PROCESSING'
                      AND processing_started_at <
                          CURRENT_TIMESTAMP - INTERVAL '1' HOUR
                """).executeUpdate();
    }
}
