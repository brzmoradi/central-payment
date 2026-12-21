package ir.tamin.finance.payment.configuration.annotations;

import ir.tamin.finance.payment.exception.LockAcquisitionException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.concurrent.locks.ReentrantLock;

@Aspect
@Component
public class LockAspect {

    private final ReentrantLock lock = new ReentrantLock();

    @Around("@annotation(ir.tamin.finance.payment.annotation.Lock)")
    public Object lock(ProceedingJoinPoint joinPoint) throws Throwable {

        if (!lock.tryLock()) {
            throw new LockAcquisitionException(
                    "Operation is already running"
            );
        }

        try {
            return joinPoint.proceed();
        } finally {
            lock.unlock();
        }
    }

}
