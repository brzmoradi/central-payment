package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.signer.SystemTypeSignerCreateCommand;
import ir.tamin.finance.payment.dto.signer.SystemTypeSignerResult;
import ir.tamin.finance.payment.dto.signer.SystemTypeSignerUpdateCommand;

public interface SystemTypeSignerService {
    SystemTypeSignerResult getSystemTypeSignerBySystemTypeId(Integer systemTypeId);
    SystemTypeSignerResult getSystemTypeSignerById(Integer id);
    SystemTypeSignerResult createSystemTypeSigner(SystemTypeSignerCreateCommand command);
    SystemTypeSignerResult updateSystemTypeSigner(Integer id , SystemTypeSignerUpdateCommand command);
}
