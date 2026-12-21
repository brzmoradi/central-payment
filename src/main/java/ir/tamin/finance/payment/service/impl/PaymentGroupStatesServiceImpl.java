package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupStatusCommand;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;
import ir.tamin.finance.payment.entity.PaymentGroupStatesEntity;
import ir.tamin.finance.payment.mapper.PaymentGroupStatesMapper;
import ir.tamin.finance.payment.repository.PaymentGroupStatesRepository;
import ir.tamin.finance.payment.service.PaymentGroupStatesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PaymentGroupStatesServiceImpl implements PaymentGroupStatesService {

    private final PaymentGroupStatesRepository paymentGroupStatesRepository;

    private final PaymentGroupStatesMapper paymentGroupStatesMapper;

    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public PaymentGroupStatesResult createPaymentGroupState(CreatePaymentGroupStatusCommand createPaymentGroupStatusCommand) {
        PaymentGroupStatesEntity entity = paymentGroupStatesMapper.toEntity(createPaymentGroupStatusCommand);
        paymentGroupStatesRepository.save(entity);
        return paymentGroupStatesMapper.toResult(entity);
    }

}
