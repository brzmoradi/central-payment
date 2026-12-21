package ir.tamin.finance.payment.configuration.annotations;

import com.fasterxml.jackson.databind.ObjectMapper;
import ir.tamin.finance.payment.dto.logactivity.CreatedLogActivityDTO;
import ir.tamin.finance.payment.exception.ApplicationException;
import ir.tamin.finance.payment.service.LogActivityService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class LogActivityAspect {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final LogActivityService logActivityService;

    private final MessageResourceHelper messageResourceHelper;

    @Around("@annotation(ir.tamin.finance.payment.annotation.LogActivity)")
    public Object lock(ProceedingJoinPoint joinPoint) throws Throwable {

        CreatedLogActivityDTO logActivity = logActivityService.createLogActivity(objectMapper.writeValueAsString(joinPoint.getArgs()), joinPoint.getSignature().getName(), joinPoint.getTarget().getClass().getSimpleName());

        try {
            Object proceed = joinPoint.proceed();
            logActivityService.updateAsSuccess(logActivity.id());
            return proceed;
        } catch (Exception e) {
            logActivityService.updateAsFailed(logActivity.id(), getExceptionErrorMessage(e));
            throw e;
        }
    }

    private String getExceptionErrorMessage(Exception e) {
        if (e instanceof ApplicationException applicationException) {
            return messageResourceHelper.getMessage(applicationException.getMessageKey());
        }
        String errorMessage = e.getMessage();

        if (StringUtils.isEmpty(errorMessage)) {
            return null;
        }

        return StringUtils.truncate(errorMessage, 400);
    }


}
