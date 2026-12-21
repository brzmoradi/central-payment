package ir.tamin.finance.payment.service.notify;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.notify.NotifyStatusResult;
import ir.tamin.finance.payment.enums.NotifyStatus;

public interface NotifyStatusWrapperService {

    NotifyStatusResult get(NotifyStatus notifyStatus);

    PagedResult<NotifyStatusResult> getAll();
}
