package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.branch.BranchGetAllResult;
import ir.tamin.finance.payment.dto.branch.BranchViewInfo;
import ir.tamin.finance.payment.entity.BranchEntity;
import ir.tamin.finance.payment.entity.ProvinceEntity;
import ir.tamin.finance.payment.enums.BranchCount;
import ir.tamin.finance.payment.enums.BranchType;
import ir.tamin.finance.payment.exception.BranchStatusNotSupportedException;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface BranchMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "code", source = "view.branchCode")
    @Mapping(target = "name", source = "view.branchName")
    @Mapping(target = "province", source = "province")
    @Mapping(target = "city.code", source = "view.cityCode")
    @Mapping(target = "city.name", source = "view.cityName")
    @Mapping(target = "management.code", source = "view.managementCode")
    @Mapping(target = "management.name", source = "view.managementName")
    @Mapping(target = "type", source = "view.branchKind", qualifiedByName = "toBranchType")
    @Mapping(target = "active", source = "view.activeCode", qualifiedByName = "toActiveValue")
    @Mapping(target = "count", source = "branchCount")
    BranchEntity toBranchEntity(BranchViewInfo view, BranchCount branchCount, ProvinceEntity province);

    @Mapping(target = "provinceCode", source = "branch.province.code")
    @Mapping(target = "provinceName", source = "branch.province.name")
    @Mapping(target = "cityCode", source = "branch.city.code")
    @Mapping(target = "cityName", source = "branch.city.name")
    @Mapping(target = "managementCode", source = "branch.management.code")
    @Mapping(target = "managementName", source = "branch.management.name")
    @Mapping(target = "type", source = "branch.type.persianName")
    @Mapping(target = "count", source = "branch.count.persianName")
    BranchGetAllResult toBranchGetAllResult(BranchEntity branch);

    @Mapping(target = "province.code", source = "provinceCode")
    @Mapping(target = "province.name", source = "provinceName")
    @Mapping(target = "city.code", source = "cityCode")
    @Mapping(target = "city.name", source = "cityName")
    @Mapping(target = "management.code", source = "managementCode")
    @Mapping(target = "management.name", source = "managementName")
    @Mapping(target = "type", source = "type")
    @Mapping(target = "count", source = "count")
    BranchEntity toBranchEntity(BranchGetAllResult result);

    @Named("toBranchType")
    default BranchType toBranchType(String branchKind) {
        return BranchType.fromCode(branchKind);
    }

    default BranchType toType(String type) {
        return BranchType.fromName(type);
    }

    default BranchCount toBranchCount(String count) {
        return BranchCount.fromName(count);
    }

    @Named("toActiveValue")
    default boolean toActiveValue(Character status) {
        return switch (status) {
            case '1' -> true;
            case '2', '0' -> false;
            default -> throw new BranchStatusNotSupportedException(status);
        };
    }
}
