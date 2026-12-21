package ir.tamin.finance.payment.service.impl;

import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.state.CreatePaymentStatesBuCmd;
import ir.tamin.finance.payment.dto.payment.state.CreatePaymentStatesCmd;
import ir.tamin.finance.payment.dto.payment.state.PaymentStatesResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.PaymentStatesEntity;
import ir.tamin.finance.payment.mapper.PaymentStatesMapper;
import ir.tamin.finance.payment.repository.PaymentStatesQueryDslRepository;
import ir.tamin.finance.payment.repository.PaymentStatesRepository;
import ir.tamin.finance.payment.service.PaymentStatesService;
import ir.tamin.springframework.security.tokencontext.TokenContext;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentStatesServiceImpl implements PaymentStatesService {

    private final PaymentStatesRepository paymentStatesRepository;
    private final PaymentStatesMapper paymentStatesMapper;
    private final EntityManager entityManager;
    private final PaymentStatesQueryDslRepository paymentStatesQueryDslRepository;
    private final TokenContext tokenContext;

    @Override
    public PaymentStatesResult setState(CreatePaymentStatesCmd createPaymentStatesCmd) {
        var entity = paymentStatesMapper.toEntity(createPaymentStatesCmd);
        PaymentEntity referencedPaymentEntity = entityManager.getReference(PaymentEntity.class, entity.getPayment().getId());
        entity.setPayment(referencedPaymentEntity);
        var savedPaymentStates = paymentStatesRepository.save(entity);
        return paymentStatesMapper.toResult(savedPaymentStates);
    }

    @Override
    public long insertState(JPAQuery<Long> selectedPaymentIds, CreatePaymentStatesBuCmd createPaymentStatesCmd) {
        String currentUserName = tokenContext.getCurrentUser().getName();
        return paymentStatesQueryDslRepository.setStatesFromRejectedPayment(selectedPaymentIds, createPaymentStatesCmd.status(), currentUserName, createPaymentStatesCmd.description());
    }

    @Override
    public PagedResult<PaymentStatesResult> getPaymentStates(Long paymentId) {
        List<PaymentStatesEntity> paymentStatesEntities = paymentStatesRepository.findAllByPayment_idOrderByCreatedDate(paymentId);
        return PagedResult.<PaymentStatesResult>builder()
                .list(paymentStatesEntities.stream().map(paymentStatesMapper::toResult).toList())
                .total(paymentStatesEntities.size())
                .build();
    }
}
