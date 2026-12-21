package ir.tamin.finance.payment.dto.createlist;

public record AggregateCalculateResult<K>(K key,
                                          long count,
                                          long sum) {
}
