package ir.tamin.finance.payment.repository.notify;

import ir.tamin.finance.payment.entity.notify.NotifyActionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface NotifyActionRepository extends JpaRepository<NotifyActionEntity, Long>,
        JpaSpecificationExecutor<NotifyActionEntity>,
        QuerydslPredicateExecutor<NotifyActionEntity> {
}
