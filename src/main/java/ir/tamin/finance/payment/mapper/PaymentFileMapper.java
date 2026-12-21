package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.PaymentExportDTO;
import ir.tamin.finance.payment.entity.PaymentEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentFileMapper {
    PaymentExportDTO map(PaymentEntity entity);
}
