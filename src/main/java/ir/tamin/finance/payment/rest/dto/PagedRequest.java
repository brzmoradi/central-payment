package ir.tamin.finance.payment.rest.dto;

import ir.tamin.framework.ws.rest.json.FilterWrapper;
import ir.tamin.framework.ws.rest.json.SortWrapper;

public record PagedRequest(FilterWrapper filter, SortWrapper sort, Integer start, Integer limit) {
}
