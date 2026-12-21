package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentReportByPersonCommand;
import ir.tamin.finance.payment.dto.payment.PaymentReportByPersonResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import org.springframework.data.domain.PageRequest;

public interface PaymentReportByPersonService<C extends PaymentReportByPersonCommand, R extends PaymentReportByPersonResult> {
    PagedResult<R> getReport(C command, PageRequest pageRequest);

    SystemTypeEnum getSystemType();
}
