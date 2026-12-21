package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.NationalityResult;
import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.service.NationalityService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NationalityServiceImpl implements NationalityService {

    private final MessageResourceHelper messageResourceHelper;

    @Cacheable(value = CacheKeyConstants.NATIONALITY_ALL_CACHE_NAME)
    @Override
    public PagedResult<NationalityResult> getAll() {
        List<NationalityResult> result = new LinkedList<>();
        for (NationalityEnum nationality : NationalityEnum.values()) {
            result.add(get(nationality.getValue()));
        }
        return PagedResult.<NationalityResult>builder()
                .total(NationalityEnum.values().length)
                .list(result)
                .build();
    }

    @Cacheable(value = CacheKeyConstants.NATIONALITY_CACHE_NAME, key = "#nationalityCode" )
    @Override
    public NationalityResult get(String nationalityCode) {
        NationalityEnum nationality = NationalityEnum.get(nationalityCode);
        return new NationalityResult(nationality.getValue(),
                messageResourceHelper.getMessage(NationalityEnum.class.getTypeName() + "." + nationality.name()));
    }
}
