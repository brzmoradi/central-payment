package ir.tamin.finance.payment.repository.customerclub;

import com.querydsl.core.types.Predicate;
import ir.tamin.finance.payment.dto.customerclub.store.CustomerClubStoreDTO;

import java.util.List;

public interface CustomerClubStoreRepository {

    List<CustomerClubStoreDTO> getStores(Predicate predicate);

}
