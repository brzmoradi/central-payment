package ir.tamin.finance.payment.repository.impl.customerclub;

import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.customerclub.store.CustomerClubStoreDTO;
import ir.tamin.finance.payment.entity.QCustomerClubPaymentEntity;
import ir.tamin.finance.payment.repository.customerclub.CustomerClubStoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class CustomerClubStoreRepositoryImpl implements CustomerClubStoreRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public List<CustomerClubStoreDTO> getStores(Predicate predicate) {
        var qCustomerClubPaymentEntity = QCustomerClubPaymentEntity.customerClubPaymentEntity;
        return queryFactory
                .select(Projections.constructor(
                        CustomerClubStoreDTO.class,
                        qCustomerClubPaymentEntity.storeId,
                        qCustomerClubPaymentEntity.storeName
                ))
                .from(qCustomerClubPaymentEntity)
                .where(predicate)
                .groupBy(qCustomerClubPaymentEntity.storeId, qCustomerClubPaymentEntity.storeName)
                .fetch();
    }
}
