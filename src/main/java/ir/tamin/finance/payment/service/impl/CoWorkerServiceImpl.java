package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.service.CoWorkerService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CoWorkerServiceImpl implements CoWorkerService {

    private final MessageResourceHelper messageResourceHelper;

    @Override
    public String coWorker(Boolean coWorker) {
        return coWorker?messageResourceHelper.getMessage("is.coWorker")
                :messageResourceHelper.getMessage("is.not.coWorker");
    }
}
