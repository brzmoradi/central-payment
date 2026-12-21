package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.province.ProvinceCreationCommand;
import ir.tamin.finance.payment.dto.province.ProvinceCreationResult;
import ir.tamin.finance.payment.dto.province.ProvinceGetOrCreateByCodeCommand;
import ir.tamin.finance.payment.dto.province.ProvinceResult;
import ir.tamin.finance.payment.dto.province.ProvinceResultList;

public interface ProvinceService {
    ProvinceCreationResult createProvince(ProvinceCreationCommand cmd);

    ProvinceResultList getAllProvinces();

    ProvinceResult getOrCreateProvinceByCode(ProvinceGetOrCreateByCodeCommand cmd);
}
