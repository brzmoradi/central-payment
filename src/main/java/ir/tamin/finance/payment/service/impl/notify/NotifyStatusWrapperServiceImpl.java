package ir.tamin.finance.payment.service.impl.notify;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.notify.NotifyStatusResult;
import ir.tamin.finance.payment.enums.NotifyStatus;
import ir.tamin.finance.payment.service.notify.NotifyStatusWrapperService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class NotifyStatusWrapperServiceImpl implements NotifyStatusWrapperService {
    private final MessageResourceHelper messageResourceHelper;

    public NotifyStatusResult get(NotifyStatus notifyStatus) {
        return new NotifyStatusResult(notifyStatus.name(), messageResourceHelper.getMessage(notifyStatus.getDeclaringClass().getName() + "." + notifyStatus.name()));
    }

    @Override
    public PagedResult<NotifyStatusResult> getAll() {
        List<NotifyStatusResult> results = Stream.of(NotifyStatus.values()).map(this::get).toList();
        return PagedResult.<NotifyStatusResult>builder()
                .list(results)
                .total(results.size()).build();
    }
}
