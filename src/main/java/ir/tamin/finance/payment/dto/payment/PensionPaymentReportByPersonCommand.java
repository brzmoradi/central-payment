package ir.tamin.finance.payment.dto.payment;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class PensionPaymentReportByPersonCommand extends PaymentReportByPersonCommand {
    private Integer periodFromDate;
    private Integer periodToDate;
    private String pensionerNumber;
    private Boolean coworker;
    private List<Integer> branchIds;
    private List<Integer> bankIds;
    private List<Integer> subSystemIds;
}
