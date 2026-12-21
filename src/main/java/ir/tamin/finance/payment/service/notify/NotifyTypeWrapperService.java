package ir.tamin.finance.payment.service.notify;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.notify.NotifyTypeResult;
import ir.tamin.finance.payment.enums.NotifyType;

public interface NotifyTypeWrapperService {

    NotifyTypeResult get(NotifyType notifyType);

    PagedResult<NotifyTypeResult> getAll();

}
