package ir.tamin.finance.payment.repository.envers;

import ir.tamin.finance.payment.dto.audit.AuditResult;
import ir.tamin.finance.payment.entity.revision.CustomRevisionEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.hibernate.envers.AuditReader;
import org.hibernate.envers.AuditReaderFactory;
import org.hibernate.envers.RevisionType;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class GenericAuditRepository {

    @PersistenceContext
    private EntityManager em;

    public <T> List<AuditResult<T>> getHistory(Class<T> clazz, Object id) {

        AuditReader reader = AuditReaderFactory.get(em);

        List<Object[]> results = reader.createQuery()
                .forRevisionsOfEntity(clazz, false, true)
                .add(org.hibernate.envers.query.AuditEntity.id().eq(id))
                .getResultList();

        return results.stream().map(row -> {

            T entity = clazz.cast(row[0]);
            CustomRevisionEntity rev = (CustomRevisionEntity) row[1];
            RevisionType type = (RevisionType) row[2];

            return new AuditResult<>(
                    entity,
                    rev.getChangedBy(),
                    rev.getChangedTimestamp(),
                    type.name(),
                    rev.getId()
            );

        }).toList();
    }
}
