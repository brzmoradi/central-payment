package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.mapper.PaymentGroupStatesMapper;
import ir.tamin.finance.payment.repository.PaymentGroupStatesRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.abstraction.PaymentGroupStateAbstractService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class PaymentGroupStateAbstractServiceImpl implements PaymentGroupStateAbstractService {

    private final PaymentGroupService paymentGroupService;
    private final PaymentGroupStatesRepository paymentGroupStatesRepository;
    private final PaymentGroupStatesMapper paymentGroupStatesMapper;


    @Override
    public PagedResult<PaymentGroupStatesResult> getAllPaymentGroupStates(Long paymentGroupId) {
        var paymentGroupResult = paymentGroupService.getById(paymentGroupId);
        if (!paymentGroupResult.getSystem().systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }
        var statesEntities = paymentGroupStatesRepository.findAllByPaymentGroupIdOrderById(paymentGroupId);

        return PagedResult.<PaymentGroupStatesResult>builder()
                .list(statesEntities.stream().map(paymentGroupStatesMapper::toResult).toList())
                .total(statesEntities.size())
                .build();
    }

    public abstract SystemTypeEnum getSystemType();


}
