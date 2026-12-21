package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCreationCommand;
import ir.tamin.finance.payment.entity.PaymentGroupEntity;
import ir.tamin.finance.payment.entity.RejectedPaymentEntity;
import ir.tamin.finance.payment.enums.RejectReasonType;
import ir.tamin.finance.payment.enums.RejectType;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface RejectedPaymentMapper {
    @Mapping(target = "systemType.id", source = "cmd.systemTypeId")
    @Mapping(target = "payment.id", source = "cmd.paymentId")
    @Mapping(target = "paymentGroup", source = "paymentGroupId")
    @Mapping(target = "rejectReasonType", ignore = true)
    @Mapping(target = "rejectReasonTitle", ignore = true)
    @Mapping(target = "id", ignore = true)
    RejectedPaymentEntity toEntity(RejectedPaymentCreationCommand cmd);

    RejectedPaymentCreationCommand toRejectedPaymentCreationCommand(Long paymentId, Long paymentGroupId, Integer systemTypeId, RejectType rejectType, String description);

    default PaymentGroupEntity mapPaymentGroup(Long id) {
        if (id == null) {
            return null;
        }

        PaymentGroupEntity paymentGroup = new PaymentGroupEntity();
        paymentGroup.setId(id);
        return paymentGroup;
    }

    @AfterMapping
    default void fillRejectReason(
            RejectedPaymentCreationCommand cmd,
            @MappingTarget RejectedPaymentEntity entity) {

        RejectReasonType rejectReasonType = RejectReasonType.getOrDefault(cmd.getRejectReasonTypeCode());
        entity.setRejectReasonType(rejectReasonType);
        if (rejectReasonType.equals(RejectReasonType.OTHERS)) {
            entity.setRejectReasonTitle(cmd.getRejectReasonTitle());
        } else {
            entity.setRejectReasonTitle(rejectReasonType.getPersianTitle());
        }
    }
}
