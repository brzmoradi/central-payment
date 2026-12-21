package ir.tamin.finance.payment.service.file;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentGroupForPaymentFileResult;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileTypeEnum;

import java.io.IOException;
import java.util.Iterator;
import java.util.function.Function;

public interface BankFileStreamGenerator<E extends PaymentQueryBankFileDTO, T> {

    GeneratedFileDTO write(Iterator<T> iterator, String header) throws IOException;

    default String generateSummaryLine(CalculatePaymentGroupForPaymentFileResult calculatePaymentGroupForPaymentFileResult) {
        return null;
    }

    Function<E, T> getMapper();

    String getFileName();

    BankFileHandleType getBank();

    FileTypeEnum getFileType();
}
