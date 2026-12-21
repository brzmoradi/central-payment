package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.NationalityResult;

public interface NationalityService {

    PagedResult<NationalityResult> getAll();

    NationalityResult get(String nationalCode);

}
