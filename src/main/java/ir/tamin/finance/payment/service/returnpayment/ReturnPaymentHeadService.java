package ir.tamin.finance.payment.service.returnpayment;

import ir.tamin.finance.payment.dto.returnedpayment.ReturnStatusWrapperDTO;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadCreationCommand;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadResult;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadUpdateStatusCommand;

public interface ReturnPaymentHeadService {
    ReturnPaymentHeadResult create(ReturnPaymentHeadCreationCommand command);

    ReturnPaymentHeadResult update(Long id, ReturnPaymentHeadUpdateStatusCommand command);

    ReturnStatusWrapperDTO getReturnStatus(Long id);

}
