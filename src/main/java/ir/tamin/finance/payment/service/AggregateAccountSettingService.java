package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.audit.AuditResult;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingResult;
import ir.tamin.finance.payment.dto.payment.setting.CreateAggregateAccountSettingCommand;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingAuditResult;
import ir.tamin.finance.payment.dto.payment.setting.UpdateAggregateAccountSettingCommand;

public interface AggregateAccountSettingService {

    AggregateAccountSettingResult get(Long id);

    AggregateAccountSettingResult find(Long id);

    AggregateAccountSettingResult create(CreateAggregateAccountSettingCommand createSettingPaymentGroupCommand);

    AggregateAccountSettingResult update(Long id, UpdateAggregateAccountSettingCommand createSettingPaymentGroupCommand);

    PagedResult<AggregateAccountSettingResult> search(PagedCommand pagedCommand);

    PagedResult<AuditResult<AggregateAccountSettingAuditResult>> getRevisions(Long id);

    PagedResult<AggregateAccountSettingResult> getBySystemId(Integer systemId,PagedCommand pagedCommand);

    void delete(Long id);

}
