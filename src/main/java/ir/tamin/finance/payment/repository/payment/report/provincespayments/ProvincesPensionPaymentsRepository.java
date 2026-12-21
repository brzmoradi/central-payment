package ir.tamin.finance.payment.repository.payment.report.provincespayments;

import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import org.springframework.stereotype.Repository;

import java.beans.Introspector;

@Repository
public class ProvincesPensionPaymentsRepository extends ProvincesPaymentsRepository<PensionPaymentEntity> {
    public ProvincesPensionPaymentsRepository(JPAQueryFactory queryFactory, PaymentTableResolverProcessor<PensionPaymentEntity> resolverProcessor) {
        super(queryFactory, resolverProcessor);
    }

    @Override
    public String getPathBuilderVariable() {
        return Introspector.decapitalize(PensionPaymentEntity.class.getSimpleName());
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
