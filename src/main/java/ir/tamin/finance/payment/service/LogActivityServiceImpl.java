package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.logactivity.CreatedLogActivityDTO;
import ir.tamin.finance.payment.entity.LogActivityEntity;
import ir.tamin.finance.payment.enums.ExecutionStatusEnum;
import ir.tamin.finance.payment.repository.LogActivityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class LogActivityServiceImpl implements LogActivityService {

    private final LogActivityRepository logActivityRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public CreatedLogActivityDTO createLogActivity(String payload, String methodName, String className) {
        log.info("payload: {}, methodName: {}, className: {}", payload, methodName, className);
        var entity = new LogActivityEntity();
        entity.setPayload(payload);
        entity.setMethodName(methodName);
        entity.setClassName(className);
        LogActivityEntity logActivityEntity = logActivityRepository.save(entity);
        return new CreatedLogActivityDTO(logActivityEntity.getId());
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void updateAsFailed(Long id, String errorMessage) {
        logActivityRepository.updateExecutionStatusAsFailed(id, errorMessage);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void updateAsSuccess(Long id) {
        logActivityRepository.updateExecutionStatus(id, ExecutionStatusEnum.SUCCESS);
    }
}
