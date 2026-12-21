package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.group.abstraction.PaymentResultMapper;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.PaymentReferenceGetRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.PaymentReferenceGetService;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public abstract class PaymentReferenceGetAbstractServiceImpl<E extends PaymentEntity, R extends PaymentResult> implements PaymentReferenceGetService<R> {

    private final PaymentReferenceGetRepository<E> repository;
    private final SystemTypeService systemTypeService;
    private final PaymentResultMapperResolverProcessor<E, R> mapperResolver;

    @Override
    public R getByReferenceIdAndSystemTypeCode(String referenceId, String systemCode) {
        var systemType = systemTypeService.getSystemTypeByCode(systemCode);
        Optional<E> payment = repository.getByReferenceIdAndSystemTypeId(referenceId, systemType.id(), systemType.systemType());
        PaymentResultMapper<E, R> mapper = mapperResolver.getMapper(systemType.systemType());
        return payment.map(mapper::toResult).orElseThrow(() ->
                new NotFoundException("Payment not found with referenceId: " + referenceId + " and systemType: " + systemCode)
        );
    }

}
