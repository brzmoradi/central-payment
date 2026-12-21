package ir.tamin.finance.payment.service.report.abstractions;

import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

import java.util.Iterator;
import java.util.function.Function;

public interface GenericReporter<E extends PaymentEntity, D> {

    byte[] generateCsv(Iterator<D> iterator, String fileName, Function<D, Long> amountExtractor);

    byte[] generateCsv(Iterator<D> iterator, String fileName, char separator, Function<D, Long> amountExtractor);

    SystemTypeEnum getSystemType();

    Function<E, D> getMapper();

    Class<D> getTargetClass();

}
