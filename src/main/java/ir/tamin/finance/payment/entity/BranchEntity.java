package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.CodeName;
import ir.tamin.finance.payment.enums.BranchCount;
import ir.tamin.finance.payment.enums.BranchType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TB_BRANCHES", uniqueConstraints = {@UniqueConstraint(name = "UK_TB_BRANCHES_CODE", columnNames = {"code"})})
public class BranchEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String code;

    private String name;

    @ManyToOne
    @JoinColumn(name = "province_id", nullable = false, foreignKey = @ForeignKey(name = "FK_TB_BRANCHES_PROVINCE_ID"))
    private ProvinceEntity province;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "code", column = @Column(name = "CITY_CODE")),
            @AttributeOverride(name = "name", column = @Column(name = "CITY_NAME"))
    })
    private CodeName city;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "code", column = @Column(name = "MANAGEMENT_CODE")),
            @AttributeOverride(name = "name", column = @Column(name = "MANAGEMENT_NAME"))
    })
    private CodeName management;

    @Enumerated(EnumType.STRING)
    private BranchType type;

    @Enumerated(EnumType.STRING)
    private BranchCount count;

    private boolean active;
}