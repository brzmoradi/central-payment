package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.notify.CreateNotifyActionCommand;
import ir.tamin.finance.payment.dto.notify.NotifyActionResult;
import ir.tamin.finance.payment.dto.notify.NotifyStatusResult;
import ir.tamin.finance.payment.dto.notify.NotifyTypeResult;
import ir.tamin.finance.payment.entity.notify.NotifyActionEntity;
import ir.tamin.finance.payment.enums.NotifyStatus;
import ir.tamin.finance.payment.enums.NotifyType;
import ir.tamin.finance.payment.service.notify.NotifyStatusWrapperService;
import ir.tamin.finance.payment.service.notify.NotifyTypeWrapperService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class NotifyActionMapper {
    @Autowired
    private NotifyTypeWrapperService notifyTypeService;

    @Autowired
    private NotifyStatusWrapperService notifyStatusService;

    @Mapping(source = "paymentGroupId", target = "paymentGroup.id")
    @Mapping(source = "systemTypeId", target = "systemType.id")
    public abstract NotifyActionEntity toCreateEntity(CreateNotifyActionCommand createNotifyActionCommand);

    @Mapping(target = "notifyTypeEnum", source = "notifyType")
    @Mapping(target = "notifyStatusEnum", source = "notifyStatus")
    public abstract NotifyActionResult toResult(NotifyActionEntity entity);


    protected NotifyStatusResult toNotifyStatus(NotifyStatus notifyStatus) {
        return notifyStatusService.get(notifyStatus);
    }


    protected NotifyTypeResult toNotifyType(NotifyType notifyType) {
        return notifyTypeService.get(notifyType);
    }

}
