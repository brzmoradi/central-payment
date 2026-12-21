package ir.tamin.finance.payment.entity;

import jakarta.persistence.*;
import lombok.Data;

@Embeddable
@Data
public class ReferencedPaymentEntity {

    @ManyToOne
    @JoinColumn(name = "bank_id")
    private BankEntity bank;

    @ManyToOne
    @JoinColumn(name = "system_id")
    private SystemTypeEntity system;

    @ManyToOne
    @JoinColumn(name = "sub_system_id")
    private SubSystemTypeEntity subSystem;

    @ManyToOne
    @JoinColumn(name = "branch_id", foreignKey = @ForeignKey(name = "FK_TB_PAYMENT_BRANCH_ID"))
    private BranchEntity branch;
}
