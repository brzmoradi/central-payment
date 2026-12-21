package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@Table(name = "TB_ALPHABET" , uniqueConstraints = {
        @UniqueConstraint(name = "UQ_TB_ALPHABET_CODE_LETTER", columnNames = {"alphabetLetter"})
})
@EqualsAndHashCode(callSuper = true)
public class AlphabetEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer alphabetCode;
    private String alphabetLetter;
    private Integer priority;
}
