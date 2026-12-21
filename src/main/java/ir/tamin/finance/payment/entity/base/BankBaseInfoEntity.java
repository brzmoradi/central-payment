package ir.tamin.finance.payment.entity.base;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "tb_bank" , schema = "baseinfo")
public class BankBaseInfoEntity {
    @Id
    @Column(name = "BANKCODE")
    private String BankCode;
    @Column(name = "BANKNAME")
    private String bankName;
    @Column(name = "STATUS")
    private Integer status;
}
