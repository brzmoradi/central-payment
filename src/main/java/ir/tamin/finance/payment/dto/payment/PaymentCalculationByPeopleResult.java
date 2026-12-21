package ir.tamin.finance.payment.dto.payment;

public record PaymentCalculationByPeopleResult(String firstName, String lastName, String nationalCode, String bank,
                                               Long amount) {
}
