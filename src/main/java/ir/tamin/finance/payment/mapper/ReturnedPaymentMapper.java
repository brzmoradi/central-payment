package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.returnedpayment.ReturnedPaymentCreationCommand;
import ir.tamin.finance.payment.dto.returnedpayment.ReturnedPaymentResult;
import ir.tamin.finance.payment.entity.PaymentGroupEntity;
import ir.tamin.finance.payment.entity.ReturnedPaymentEntity;
import ir.tamin.finance.payment.enums.PublishStatus;
import ir.tamin.finance.payment.enums.ReturnType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReturnedPaymentMapper {
    @Mapping(target = "payment.id", source = "cmd.paymentId")
    @Mapping(target = "paymentGroupDetail.id", source = "paymentGroupId")
    @Mapping(target = "id", ignore = true)
    ReturnedPaymentEntity toEntity(ReturnedPaymentCreationCommand cmd);

    @Mapping(target ="paymentId" ,source = "payment.id")
    @Mapping(target ="paymentGroupDetailId" ,source = "paymentGroupDetail.id")
    ReturnedPaymentResult toReturnedPaymentResult(ReturnedPaymentEntity entity);

    ReturnedPaymentCreationCommand toReturnedPaymentCreationCommand(Long paymentId, Long paymentGroupId, ReturnType returnType,
                                                                    String description, PublishStatus publishStatus);

    default PaymentGroupEntity mapPaymentGroup(Long id) {
        if (id == null) {
            return null;
        }

        PaymentGroupEntity paymentGroup = new PaymentGroupEntity();
        paymentGroup.setId(id);
        return paymentGroup;
    }
}
