package ir.tamin.finance.payment.service.customerclub.impl;

import com.querydsl.core.types.dsl.PathBuilder;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.customerclub.store.CustomerClubStoreDTO;
import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.customerclub.CustomerClubStoreRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.customerclub.CustomerClubStoreService;
import ir.tamin.finance.payment.util.QueryDslFilterConverter;
import ir.tamin.finance.payment.util.filter.JalaliDateFilterValidator;
import ir.tamin.framework.ws.rest.json.FilterWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerClubStoreServiceImpl implements CustomerClubStoreService {

    private final SystemTypeService systemTypeService;
    private final CustomerClubStoreRepository customerClubStoreRepository;
    private final PaymentTableResolverProcessor<CustomerClubPaymentEntity> paymentTableResolverProcessor;

    @Override
    public PagedResult<CustomerClubStoreDTO> getStores(FilterWrapper filter) {
        var systemType = systemTypeService.getSystemTypeByType(SystemTypeEnum.CUSTOMER_CLUB);

        JalaliDateFilterValidator.ValidateDateRangeInRequireFilter(filter, JalaliDateFilterValidator.DateField.EFFECTIVE_DATE);

        var paymentTableResolver = paymentTableResolverProcessor.getPaymentTableResolver(systemType.systemType());

        var paymentPathBuilder = new PathBuilder<>(paymentTableResolver.getEntityType(), paymentTableResolver.table().getMetadata());
        var predicate = QueryDslFilterConverter.toPredicate(filter, paymentPathBuilder);
        List<CustomerClubStoreDTO> customerClubStoreDTOS = customerClubStoreRepository.getStores(predicate);

        return PagedResult.<CustomerClubStoreDTO>builder()
                .list(customerClubStoreDTOS)
                .total(customerClubStoreDTOS.size()).build();
    }
}
