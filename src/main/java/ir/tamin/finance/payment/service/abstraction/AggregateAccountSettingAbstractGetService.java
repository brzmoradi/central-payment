package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface AggregateAccountSettingAbstractGetService {
    PagedResult<AggregateAccountSettingResult> get(PagedCommand pagedCommand);

    AggregateAccountSettingResult get(Long id);

    SystemTypeEnum getSystemType();

}
