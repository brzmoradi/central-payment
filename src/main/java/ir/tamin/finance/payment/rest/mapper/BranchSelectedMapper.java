package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.branch.BranchSelectedCommand;
import ir.tamin.finance.payment.rest.dto.branch.BranchesSelectedRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BranchSelectedMapper {

    BranchSelectedCommand toCommand(BranchesSelectedRequest request);

}
