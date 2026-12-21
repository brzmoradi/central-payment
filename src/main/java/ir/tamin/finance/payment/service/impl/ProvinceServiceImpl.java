package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.dto.province.ProvinceCreationCommand;
import ir.tamin.finance.payment.dto.province.ProvinceCreationResult;
import ir.tamin.finance.payment.dto.province.ProvinceGetOrCreateByCodeCommand;
import ir.tamin.finance.payment.dto.province.ProvinceResult;
import ir.tamin.finance.payment.dto.province.ProvinceResultList;
import ir.tamin.finance.payment.entity.ProvinceEntity;
import ir.tamin.finance.payment.mapper.ProvinceMapper;
import ir.tamin.finance.payment.repository.ProvinceRepository;
import ir.tamin.finance.payment.service.ProvinceService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProvinceServiceImpl implements ProvinceService {

    private final ProvinceMapper provinceMapper;
    private final ProvinceRepository provinceRepository;

    @Override
    public ProvinceCreationResult createProvince(ProvinceCreationCommand cmd) {
        var provinceEntity = provinceMapper.toProvinceEntity(cmd);
        var province = provinceRepository.save(provinceEntity);
        return new ProvinceCreationResult(province.getId(), province.getCode(), province.getName());
    }

    @Override
    @CacheEvict(value = CacheKeyConstants.BRANCH_CACHE_NAME, allEntries = true)
    public ProvinceResult getOrCreateProvinceByCode(ProvinceGetOrCreateByCodeCommand cmd) {
        var provinceEntity = provinceRepository.findByCode(cmd.code())
                .orElseGet(() -> {
                    var province = new ProvinceEntity();
                    province.setCode(cmd.code());
                    province.setName(cmd.name());
                    return provinceRepository.save(province);
                });

        return provinceMapper.toProvinceResult(provinceEntity);
    }

    @Override
    public ProvinceResultList getAllProvinces() {
        var provincesResult = provinceRepository.findAll().stream()
                .map(provinceMapper::toProvinceResult)
                .toList();

        return provinceMapper.toProvinceResultList(provincesResult, (long) provincesResult.size());
    }
}
