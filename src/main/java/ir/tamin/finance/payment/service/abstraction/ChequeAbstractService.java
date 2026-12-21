package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.dto.payment.ChequeResult;
import ir.tamin.finance.payment.dto.payment.cheque.CreateChequeCommand;
import ir.tamin.finance.payment.dto.payment.cheque.UpdateChequeCommand;

public interface ChequeAbstractService {

    ChequeResult createCheque(Long paymentGroupId, CreateChequeCommand createChequeCommand);

    ChequeResult updateCheque(Long paymentGroupId, UpdateChequeCommand createChequeCommand);

    void deleteCheque(Long paymentGroupId);
}
