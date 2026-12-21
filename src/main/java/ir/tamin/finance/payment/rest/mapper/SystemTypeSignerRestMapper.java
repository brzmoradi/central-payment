package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.signer.SystemTypeSignerCreateCommand;
import ir.tamin.finance.payment.dto.signer.SystemTypeSignerUpdateCommand;
import ir.tamin.finance.payment.rest.dto.sign.setting.SystemTypeSignerCreateRequest;
import ir.tamin.finance.payment.rest.dto.sign.setting.SystemTypeSignerUpdateRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SystemTypeSignerRestMapper {
    SystemTypeSignerCreateCommand toCreateCommand(SystemTypeSignerCreateRequest systemTypeSignerCreateRequest);

    SystemTypeSignerUpdateCommand toUpdateCommand(SystemTypeSignerUpdateRequest systemTypeSignerUpdateRequest);
}
