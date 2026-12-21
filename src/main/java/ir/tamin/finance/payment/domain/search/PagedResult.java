package ir.tamin.finance.payment.domain.search;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.function.Function;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagedResult<T> {
    private List<T> list;
    private long total;

    public static <T, E> PagedResult<T> create(Page<E> page, Function<E, T> mapper) {
        return PagedResult
                .<T>builder()
                .total(page.getTotalElements())
                .list(page.getContent().stream().map(mapper).toList())
                .build();
    }

    public static <T> PagedResult<T> create(Page<T> page) {
        return PagedResult
                .<T>builder()
                .total(page.getTotalElements())
                .list(page.getContent().stream().toList())
                .build();
    }
}
