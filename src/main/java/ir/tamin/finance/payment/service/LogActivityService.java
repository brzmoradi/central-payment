package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.logactivity.CreatedLogActivityDTO;

public interface LogActivityService {

    CreatedLogActivityDTO createLogActivity(String payload, String methodName, String className);

    void updateAsFailed(Long id, String errorMessage);

    void updateAsSuccess(Long id);

}
