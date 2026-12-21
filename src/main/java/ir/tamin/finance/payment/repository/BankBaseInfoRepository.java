package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.base.BankBaseInfoEntity;
import org.springframework.data.repository.CrudRepository;

public interface BankBaseInfoRepository extends CrudRepository<BankBaseInfoEntity, String> {
}
