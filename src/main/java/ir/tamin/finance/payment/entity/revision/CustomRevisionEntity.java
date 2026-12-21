package ir.tamin.finance.payment.entity.revision;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.envers.RevisionEntity;
import org.hibernate.envers.RevisionNumber;
import org.hibernate.envers.RevisionTimestamp;

import java.time.LocalDateTime;

@Entity
@RevisionEntity(CustomRevisionListener.class)
@Table(name = "REVINFO")
@Data
public class CustomRevisionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rev_seq")
    @SequenceGenerator(
            name = "rev_seq",
            sequenceName = "REVINFO_SEQ",
            allocationSize = 1
    )
    @RevisionNumber
    private int id;

    @RevisionTimestamp
    private LocalDateTime changedTimestamp;

    private String changedBy;
}
