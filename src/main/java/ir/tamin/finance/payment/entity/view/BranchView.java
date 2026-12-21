package ir.tamin.finance.payment.entity.view;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class BranchView {

    @Id
    private Integer id;
}
