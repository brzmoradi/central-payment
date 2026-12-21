package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.customerclub.store.CustomerClubStoreDTO;
import ir.tamin.framework.ws.rest.json.FilterWrapper;

public interface CustomerClubStoreService {
    PagedResult<CustomerClubStoreDTO> getStores(FilterWrapper filter);
}
