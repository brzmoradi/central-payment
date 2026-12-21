package ir.tamin.finance.payment.util;

import com.alibaba.excel.EasyExcel;
import ir.tamin.finance.payment.dto.AccountNationalCodePair;
import ir.tamin.finance.payment.dto.BankRejectedPaymentFileExcelRow;
import ir.tamin.finance.payment.exception.BadRequestException;

import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

public class ExcelReader {

    public static List<AccountNationalCodePair> ReadRejectedAccountNationalCodePairs(InputStream inputStream) {
        List<BankRejectedPaymentFileExcelRow> rows = EasyExcel.read(inputStream)
                .head(BankRejectedPaymentFileExcelRow.class)
                .ignoreEmptyRow(true)
                .sheet()
                .doReadSync();

        List<AccountNationalCodePair> pairs = rows.stream()
                .filter(r -> r != null &&
                        (r.getAccountNumber() != null && !r.getAccountNumber().isBlank()) &&
                        (r.getNationalCode() != null && !r.getNationalCode().isBlank()))
                .map(r -> new AccountNationalCodePair(
                        r.getAccountNumber().trim(),
                        r.getNationalCode().trim()
                ))
                .distinct()
                .collect(Collectors.toList());

        if (pairs.isEmpty()) {
            throw new BadRequestException("format.file.error");
        }
        return pairs;
    }

}
