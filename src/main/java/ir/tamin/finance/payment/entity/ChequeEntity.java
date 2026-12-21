package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseUpdatedEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Entity
@Data
@Table(name = ChequeEntity.TABLE_NAME)
@EqualsAndHashCode(callSuper = true)
public class ChequeEntity extends BaseUpdatedEntity {

    public final static String TABLE_NAME = "TB_CHEQUE";
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    private String chequeNumber;
    private Long chequeAmount;
    private LocalDate chequeDate;
    private String description;

    @OneToOne(mappedBy = "cheque")
    private PaymentGroupEntity paymentGroup;
}
