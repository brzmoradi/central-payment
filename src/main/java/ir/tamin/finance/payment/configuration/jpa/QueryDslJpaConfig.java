package ir.tamin.finance.payment.configuration.jpa;


import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.OracleTemplates;
import com.querydsl.sql.SQLQueryFactory;
import com.querydsl.sql.SQLTemplates;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class QueryDslJpaConfig {


    @Bean
    public SQLQueryFactory sqlQueryFactory(DataSource dataSource) {

        SQLTemplates templates =
                OracleTemplates.builder()
                        .printSchema()
                        .build();

        com.querydsl.sql.Configuration configuration =
                new com.querydsl.sql.Configuration(templates);

        return new SQLQueryFactory(configuration, dataSource);
    }

    @Bean
    public JPAQueryFactory jpaQueryFactory(EntityManager entityManager) {
        return new JPAQueryFactory(entityManager);
    }

}
