package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.dto.branch.BranchViewInfo;
import ir.tamin.finance.payment.entity.view.BranchView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BranchViewRepository extends JpaRepository<BranchView, Integer> {

    @Query(value = "SELECT PROVINCECODE AS provinceCode, PROVINCENAME AS provinceName, CITYCODE AS cityCode, " +
            "CITYNAME AS cityName, BRHCODE AS branchCode, BRHNAME AS branchName, BRHKIND AS branchKind," +
            " MANAGEMENTCODE AS managementCode," + " MANAGEMENTNAME AS managementName,STATUS AS activeCode" +
            " FROM VW_BRANCHE", nativeQuery = true)
    List<BranchViewInfo> findAllBranchView();
}
