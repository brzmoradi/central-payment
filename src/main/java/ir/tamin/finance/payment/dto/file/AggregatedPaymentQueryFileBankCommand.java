package ir.tamin.finance.payment.dto.file;

import ir.tamin.finance.payment.enums.AggregateType;

public record AggregatedPaymentQueryFileBankCommand(String nationalCode, String accountNumber, String name ,
                                                    AggregateType aggregateType) {
}
