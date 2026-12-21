package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.branch.BranchViewInfo;
import ir.tamin.finance.payment.dto.province.ProvinceCreationCommand;
import ir.tamin.finance.payment.dto.province.ProvinceCreationResult;
import ir.tamin.finance.payment.dto.province.ProvinceGetOrCreateByCodeCommand;
import ir.tamin.finance.payment.dto.province.ProvinceResult;
import ir.tamin.finance.payment.dto.province.ProvinceResultList;
import ir.tamin.finance.payment.entity.ProvinceEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class ProvinceMapper {

    @Autowired
    protected BranchMapper branchMapper;

    @Mapping(target = "code", source = "provinceCode")
    @Mapping(target = "name", source = "provinceName")
    public abstract ProvinceCreationCommand toProvinceCreationCommand(BranchViewInfo view);

    public abstract ProvinceEntity toProvinceEntity(ProvinceCreationCommand cmd);

    public abstract ProvinceEntity toProvinceEntity(ProvinceCreationResult result);

    public abstract ProvinceEntity toProvinceEntity(ProvinceResult result);

    public abstract ProvinceResult toProvinceResult(ProvinceEntity provinceEntity);

    public abstract ProvinceResultList toProvinceResultList(List<ProvinceResult> list, Long total);

    public abstract ProvinceGetOrCreateByCodeCommand toProvinceGetOrCreateByCodeCommand(String code, String name);

}
