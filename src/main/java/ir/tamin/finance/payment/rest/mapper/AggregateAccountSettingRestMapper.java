package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.payment.setting.CreateAggregateAccountSettingCommand;
import ir.tamin.finance.payment.dto.payment.setting.UpdateAggregateAccountSettingCommand;
import ir.tamin.finance.payment.rest.dto.aggregateaccount.CreateAggregateAccountSettingRequest;
import ir.tamin.finance.payment.rest.dto.aggregateaccount.UpdateAggregateAccountSettingRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AggregateAccountSettingRestMapper {

    CreateAggregateAccountSettingCommand toCommand(CreateAggregateAccountSettingRequest request);

    UpdateAggregateAccountSettingCommand toCommand(UpdateAggregateAccountSettingRequest request);

}
