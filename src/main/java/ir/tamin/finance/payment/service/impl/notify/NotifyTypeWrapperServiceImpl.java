package ir.tamin.finance.payment.service.impl.notify;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.notify.NotifyTypeResult;
import ir.tamin.finance.payment.enums.NotifyType;
import ir.tamin.finance.payment.service.notify.NotifyTypeWrapperService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class NotifyTypeWrapperServiceImpl implements NotifyTypeWrapperService {

    private final MessageResourceHelper messageResourceHelper;

    @Override
    public NotifyTypeResult get(NotifyType notifyType) {
        return new NotifyTypeResult(notifyType.name(), messageResourceHelper.getMessage(notifyType.getDeclaringClass().getName() + "." + notifyType.name()));
    }

    @Override
    public PagedResult<NotifyTypeResult> getAll() {
        List<NotifyTypeResult> results = Stream.of(NotifyType.values()).map(this::get).toList();
        return PagedResult.<NotifyTypeResult>builder()
                .list(results)
                .total(results.size()).build();
    }
}
