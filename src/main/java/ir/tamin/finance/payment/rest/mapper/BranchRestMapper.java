package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.branch.BranchUpdateCommand;
import ir.tamin.finance.payment.rest.dto.branch.BranchUpdateRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BranchRestMapper {
    BranchUpdateCommand toBranchUpdateCommand(Integer id, BranchUpdateRequest request);
}
