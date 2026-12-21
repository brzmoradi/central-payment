package ir.tamin.finance.payment.entity.customerclub;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = CustomerClubApplicationTypeEntity.TABLE_NAME)
@AllArgsConstructor
@NoArgsConstructor
public class CustomerClubApplicationTypeEntity {
    public final static String TABLE_NAME = "TB_CUSTOMER_CLUB_APPLICATION_TYPE";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer code;

    private String title;

    private Integer priority;

    private Boolean isActive;

}
