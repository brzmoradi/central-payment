package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.signer.SystemTypeSignerCreateCommand;
import ir.tamin.finance.payment.dto.signer.SystemTypeSignerResult;
import ir.tamin.finance.payment.entity.SystemTypeSignerEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SystemTypeSignerMapper {
    SystemTypeSignerEntity toEntity(SystemTypeSignerCreateCommand systemTypeSignerCreateCommand);
    SystemTypeSignerResult toResult(SystemTypeSignerEntity systemTypeSignerEntity);
}
