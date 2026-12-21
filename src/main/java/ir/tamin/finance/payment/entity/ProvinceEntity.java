package ir.tamin.finance.payment.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Table(name = "TB_PROVINCES", uniqueConstraints = {@UniqueConstraint(name = "UK_TB_PROVINCES_CODE", columnNames = {"code"})})
@Entity
public class ProvinceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String code;
    private String name;

    @OneToMany(mappedBy = "province", fetch = FetchType.EAGER)
    private List<BranchEntity> branches = new ArrayList<>();
}
