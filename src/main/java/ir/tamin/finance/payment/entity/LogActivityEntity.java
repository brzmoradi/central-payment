package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseEntity;
import ir.tamin.finance.payment.entity.converter.ExecutionStatusConverter;
import ir.tamin.finance.payment.enums.ExecutionStatusEnum;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
@Entity
@Table(name = LogActivityEntity.TABLE_NAME)
public class LogActivityEntity extends BaseEntity {

    public static final String TABLE_NAME = "tb_log_activity";


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String payload;
    private String methodName;
    private String className;

    private String errorMessage;

    @Convert(converter = ExecutionStatusConverter.class)
    private ExecutionStatusEnum executionStatus;

}
