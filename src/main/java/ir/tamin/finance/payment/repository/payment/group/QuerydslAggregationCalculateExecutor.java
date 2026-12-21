package ir.tamin.finance.payment.repository.payment.group;

import com.querydsl.core.Tuple;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.createlist.AggregateCalculateResult;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
@Getter
public class QuerydslAggregationCalculateExecutor {

    private final JPAQueryFactory queryFactory;

    public <K> List<AggregateCalculateResult<K>> aggregateCalculate(
            Expression<K> groupByExpr,
            NumberExpression<Long> amountExpr,
            NumberExpression<Long> idExpr,
            EntityPath<?> from,
            BooleanExpression predicate
    ) {
        return queryFactory
                .select(groupByExpr, idExpr.count(), amountExpr.sum().coalesce(0L))
                .from(from)
                .leftJoin(QPaymentGroupDetailEntity.paymentGroupDetailEntity)
                .on(QPaymentGroupDetailEntity.paymentGroupDetailEntity.id.eq(idExpr))
                .where(predicate)
                .groupBy(groupByExpr)
                .fetch()
                .stream()
                .map(t -> new AggregateCalculateResult<>(
                        t.get(groupByExpr),
                        t.get(idExpr.count()),
                        t.get(amountExpr.sum().coalesce(0L))
                ))
                .toList();
    }

    public List<Tuple> aggregateCalculationBySumAndCount(List<? extends Expression<?>> groupByExprs,
                                                         NumberExpression<Long> amountExpr,
                                                         NumberExpression<Long> idExpr,
                                                         EntityPath<?> from,
                                                         BooleanExpression predicate) {
        List<Expression<?>> select = new ArrayList<>(groupByExprs);
        select.add(idExpr.count());
        select.add(amountExpr.sum().coalesce(0L));

        Expression<?>[] groupByArray = groupByExprs.toArray(new Expression[0]);

        return queryFactory
                .select(select.toArray(new Expression[0]))
                .from(from)
                .leftJoin(QPaymentGroupDetailEntity.paymentGroupDetailEntity)
                .on(QPaymentGroupDetailEntity.paymentGroupDetailEntity.id.eq(idExpr))
                .where(predicate)
                .groupBy(groupByArray)
                .fetch();
    }
}
