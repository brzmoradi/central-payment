package ir.tamin.finance.payment.dto;

import ir.tamin.framework.ws.rest.json.FilterWrapper;
import ir.tamin.framework.ws.rest.json.SortWrapper;
import org.springframework.data.domain.PageRequest;

public record PagedCommand(FilterWrapper filter, SortWrapper sort, PageRequest pageRequest) {
}
