package ir.tamin.finance.payment.mapper.returnpayment;

import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadClaimResult;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadCreationCommand;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadResult;
import ir.tamin.finance.payment.entity.PaymentGroupEntity;
import ir.tamin.finance.payment.entity.ReturnPaymentHeadEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ReturnPaymentHeadMapper {

    @Mapping(source = "paymentGroupId", target = "paymentGroup", qualifiedByName = "toPaymentGroup")
    @Mapping(source = "systemTypeId", target = "systemType.id")
    ReturnPaymentHeadEntity toEntity(ReturnPaymentHeadCreationCommand command);


    ReturnPaymentHeadResult toResult(ReturnPaymentHeadEntity returnPaymentHeadEntity);


    ReturnPaymentHeadClaimResult toClaimResult(ReturnPaymentHeadEntity returnPaymentHeadEntity);


    @Named("toPaymentGroup")
    default PaymentGroupEntity toPaymentGroup(Long id) {
        if (id == null) {
            return null;
        }

        PaymentGroupEntity entity = new PaymentGroupEntity();
        entity.setId(id);
        return entity;
    }

}
