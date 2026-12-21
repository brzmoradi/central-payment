package ir.tamin.finance.payment.service.impl;

import com.querydsl.core.types.dsl.PathBuilder;
import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.branch.BranchGetAllResult;
import ir.tamin.finance.payment.dto.branch.BranchUpdateCommand;
import ir.tamin.finance.payment.dto.branch.BranchUpdateResult;
import ir.tamin.finance.payment.dto.branch.BranchViewInfo;
import ir.tamin.finance.payment.dto.branch.TempProvinceBranchResult;
import ir.tamin.finance.payment.dto.branch.TreeNode;
import ir.tamin.finance.payment.dto.province.ProvinceCreationResult;
import ir.tamin.finance.payment.dto.province.ProvinceTreeResultList;
import ir.tamin.finance.payment.entity.BranchEntity;
import ir.tamin.finance.payment.entity.ProvinceEntity;
import ir.tamin.finance.payment.entity.base.CodeName;
import ir.tamin.finance.payment.enums.BranchCount;
import ir.tamin.finance.payment.enums.BranchType;
import ir.tamin.finance.payment.exception.BranchStatusNotSupportedException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.BranchMapper;
import ir.tamin.finance.payment.mapper.ProvinceMapper;
import ir.tamin.finance.payment.repository.BranchNativeRepository;
import ir.tamin.finance.payment.repository.BranchRepository;
import ir.tamin.finance.payment.repository.BranchViewRepository;
import ir.tamin.finance.payment.service.BranchService;
import ir.tamin.finance.payment.service.ProvinceService;
import ir.tamin.finance.payment.util.QueryDslFilterConverter;
import ir.tamin.finance.payment.util.QueryDslSortConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.beans.Introspector;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static ir.tamin.finance.payment.constant.GeneralConstants.BRANCH_PREFIX;
import static ir.tamin.finance.payment.constant.GeneralConstants.IRAN;
import static ir.tamin.finance.payment.constant.GeneralConstants.IRAN_ID;
import static ir.tamin.finance.payment.constant.GeneralConstants.MANAGEMENT_PREFIX;
import static ir.tamin.finance.payment.constant.GeneralConstants.PROVINCE_PREFIX;
import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.BRANCH_NOT_FOUND_EXCEPTION;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final BranchViewRepository branchViewRepository;
    private final BranchMapper branchMapper;
    private final ProvinceService provinceService;
    private final ProvinceMapper provinceMapper;
    private final BranchNativeRepository branchNativeRepository;
    private static final Set<String> ALLOWED_SORT_PROPERTIES = Set.of("id", "city.name", "type");

    @Transactional
    @Override
    @CacheEvict(value = CacheKeyConstants.BRANCH_CODE_CACHE_NAME, allEntries = true)
    public void syncBranches() {
        var branchEntityList = branchRepository.findAll();
        var brancheViewList = branchViewRepository.findAllBranchView();
        if (branchEntityList.isEmpty()) {
            creatBranchesAndProvinces(brancheViewList);
        } else {
            updateBranchesAndProvinces(brancheViewList, branchEntityList);
        }
    }

    @Override
    public ProvinceTreeResultList getAllProvincialBranches(PagedCommand pagedCommand) {
        var branchPathBuilder = new PathBuilder<>(BranchEntity.class, Introspector.decapitalize(BranchEntity.class.getSimpleName()));
        var predicate = QueryDslFilterConverter.toPredicate(pagedCommand.filter(), branchPathBuilder);
        var orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(pagedCommand.sort(), branchPathBuilder, ALLOWED_SORT_PROPERTIES);
        List<TempProvinceBranchResult> branches = branchNativeRepository.findProvincialBranches(predicate, orderSpecifiers);
        var provinces = buildProvinceTree(branches);

        return new ProvinceTreeResultList(List.of(new TreeNode(IRAN, IRAN_ID, provinces)));
    }

    private List<TreeNode> buildProvinceTree(List<TempProvinceBranchResult> branches) {
        Map<Integer, List<TempProvinceBranchResult>> groupedByProvince =
                branches.stream().collect(Collectors.groupingBy(TempProvinceBranchResult::provinceId));

        return groupedByProvince.values()
                .stream()
                .map(provinceBranches -> {
                    TempProvinceBranchResult first = provinceBranches.getFirst();

                    return new TreeNode(
                            first.provinceName(),
                            PROVINCE_PREFIX + first.provinceId(),
                            buildManagementNodes(provinceBranches)
                    );
                })
                .toList();
    }

    private List<TreeNode> buildManagementNodes(List<TempProvinceBranchResult> provinceBranches) {
        return provinceBranches.stream()
                .filter(this::isManagementBranch)
                .map(management -> new TreeNode(
                        management.branchName() + management.branchCode(),
                        MANAGEMENT_PREFIX + management.branchId(),
                        buildChildNodes(provinceBranches, management)
                ))
                .toList();
    }

    private List<TreeNode> buildChildNodes(List<TempProvinceBranchResult> provinceBranches, TempProvinceBranchResult management) {

        return provinceBranches.stream()
                .filter(branch -> management.branchCode().equals(branch.managementCode())
                        && !branch.branchCode().equals(management.branchCode()))
                .map(branch -> new TreeNode(
                        branch.branchName() + branch.branchCode(),
                        BRANCH_PREFIX + branch.branchId(),
                        List.of()))
                .toList();
    }

    private boolean isManagementBranch(TempProvinceBranchResult branch) {
        return Objects.equals(branch.branchCode(), branch.managementCode());
    }

    @Override
    @CacheEvict(value = CacheKeyConstants.BRANCH_CODE_CACHE_NAME, allEntries = true)
    public BranchUpdateResult updateBranch(BranchUpdateCommand request) {
        var branch = getBranch(request.id());
        var savedBranch = update(request, branch);

        return new BranchUpdateResult(savedBranch.getId());
    }

    private void updateBranchesAndProvinces(List<BranchViewInfo> brancheViewList, List<BranchEntity> branchEntityList) {
        for (BranchViewInfo branchViewInfo : brancheViewList) {
            var branchEntity = getBranchEntity(branchEntityList, branchViewInfo);
            createOrUpdateByBranchView(branchEntity, branchViewInfo);
        }
    }

    private void createOrUpdateByBranchView(Optional<BranchEntity> branchEntityOpt, BranchViewInfo branchView) {
        BranchEntity branchEntity;
        if (branchEntityOpt.isPresent()) {
            branchEntity = branchEntityOpt.get();
        } else {
            branchEntity = new BranchEntity();
            branchEntity.setCount(BranchCount.LESS_THAN_2000);
        }
        branchEntity.setCode(branchView.getBranchCode());
        branchEntity.setName(branchView.getBranchName());
        branchEntity.setCity(new CodeName(branchView.getCityCode(), branchView.getCityName()));
        branchEntity.setManagement(new CodeName(branchView.getManagementCode(), branchView.getManagementName()));
        branchEntity.setActive(toActiveValue(branchView.getActiveCode()));
        branchEntity.setType(BranchType.fromCode(branchView.getBranchKind()));
        branchEntity.setProvince(getProvinceEntity(branchView, branchEntity));
        branchRepository.save(branchEntity);
    }

    private ProvinceEntity getProvinceEntity(BranchViewInfo branchView, BranchEntity branchEntity) {
        return Optional.ofNullable(branchEntity.getProvince())
                .filter(province -> province.getCode().equals(branchView.getProvinceCode()))
                .orElseGet(() -> {
                    var getProvinceCmd = provinceMapper.toProvinceGetOrCreateByCodeCommand(branchView.getProvinceCode(), branchView.getProvinceName());
                    var provinceResult = provinceService.getOrCreateProvinceByCode(getProvinceCmd);
                    return provinceMapper.toProvinceEntity(provinceResult);
                });
    }

    private Optional<BranchEntity> getBranchEntity(List<BranchEntity> brancheEntityList, BranchViewInfo branchViewInfo) {
        return brancheEntityList.stream()
                .filter(branchEntity -> branchViewInfo.getBranchCode().equals(branchEntity.getCode()))
                .findFirst();
    }

    private void creatBranchesAndProvinces(List<BranchViewInfo> brancheViewList) {
        brancheViewList.stream()
                .collect(Collectors.groupingBy(BranchViewInfo::getProvinceCode))
                .forEach((provinceCode, branchViews) -> {
                    var provinceResult = createProvince(branchViews);
                    branchViews.forEach(branchViewInfo -> createBranch(branchViewInfo, provinceResult));
                });
    }

    private void createBranch(BranchViewInfo branchViewInfo, ProvinceCreationResult provinceResult) {
        var branchEntity = branchMapper.toBranchEntity(branchViewInfo, BranchCount.LESS_THAN_2000, provinceMapper.toProvinceEntity(provinceResult));
        branchRepository.save(branchEntity);
    }

    private ProvinceCreationResult createProvince(List<BranchViewInfo> branchViews) {
        var firstBranchView = branchViews.getFirst();
        return provinceService.createProvince(provinceMapper.toProvinceCreationCommand(firstBranchView));
    }

    private boolean toActiveValue(Character status) {
        return switch (status) {
            case '1' -> true;
            case '2', '0' -> false;
            default -> throw new BranchStatusNotSupportedException(status);
        };
    }

    private BranchEntity getBranch(Integer id) {
        return branchRepository.findById(id).orElseThrow(() -> new NotFoundException(BRANCH_NOT_FOUND_EXCEPTION));
    }

    private BranchEntity update(BranchUpdateCommand updateCommand, BranchEntity branchEntity) {
        branchEntity.setCount(updateCommand.branchCount());
        return branchRepository.save(branchEntity);
    }

    @Cacheable(value = CacheKeyConstants.BRANCH_CODE_CACHE_NAME, key = "#branchCode")
    @Override
    public BranchGetAllResult findBranchByCode(String branchCode) {
        return branchRepository.findByCode(branchCode)
                .map(branchMapper::toBranchGetAllResult)
                .orElse(null);
    }
}
