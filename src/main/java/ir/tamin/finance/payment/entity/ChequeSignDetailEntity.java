package ir.tamin.finance.payment.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = ChequeSignDetailEntity.TABLE_NAME)
public class ChequeSignDetailEntity {

    public final static String TABLE_NAME = "cheque_sign_detail";

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    private Long chequeId;
    private String signNumber;
    private LocalDateTime signTime;
    private String signUser;
    private String verifiedTokenId;
}
