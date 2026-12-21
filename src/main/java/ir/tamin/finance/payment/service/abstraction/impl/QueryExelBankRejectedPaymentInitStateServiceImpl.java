package ir.tamin.finance.payment.service.abstraction.impl;

import com.alibaba.excel.EasyExcel;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.bank.QueryBankRejectedPaymentInitStateCommand;
import ir.tamin.finance.payment.dto.file.ExelFileResult;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.file.BankRejectedPaymentInitState.BankRejectedPaymentInitStateMapper;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.QueryBankRejectedPaymentInitStateService;
import ir.tamin.finance.payment.service.abstraction.QueryExelBankRejectedPaymentInitStateService;
import ir.tamin.finance.payment.service.processor.BankRejectedPensionPaymentInitStateMapperProcessor;
import lombok.RequiredArgsConstructor;

import java.io.ByteArrayOutputStream;
import java.util.List;

@RequiredArgsConstructor
public abstract class QueryExelBankRejectedPaymentInitStateServiceImpl<R extends PaymentResult, T> implements QueryExelBankRejectedPaymentInitStateService<T> {

    private final QueryBankRejectedPaymentInitStateService<R> queryBankRejectedPaymentInitStateService;
    private final BankRejectedPensionPaymentInitStateMapperProcessor<R, T> mapperProcessor;
    private final SystemTypeService systemTypeService;

    @Override
    public ExelFileResult exelReport(QueryBankRejectedPaymentInitStateCommand command) {
        SystemTypeResult systemType = systemTypeService.getSystemTypeByType(getSystemType());
        PagedResult<R> pagedResult = queryBankRejectedPaymentInitStateService.query(command);

        if (pagedResult.getTotal() == 0 || pagedResult.getList().isEmpty()) {
            throw new BadRequestException("no.payment.found.for.rejected.bank.file");
        }

        BankRejectedPaymentInitStateMapper<R, T> mapper =
                mapperProcessor.getMapper(systemType.systemType());

        List<T> rows = pagedResult.getList()
                .stream()
                .map(mapper::map)
                .toList();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        EasyExcel.write(outputStream, rows.get(0).getClass())
                .sheet("report")
                .doWrite(rows);

        return new ExelFileResult(
                outputStream.toByteArray(),
                "bank-rejected-payments.xlsx"
        );
    }


    public abstract SystemTypeEnum getSystemType();
}
