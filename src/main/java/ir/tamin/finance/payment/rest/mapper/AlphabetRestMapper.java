package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.alphabet.AlphabetCreationCommand;
import ir.tamin.finance.payment.dto.alphabet.AlphabetUpdateCommand;
import ir.tamin.finance.payment.rest.dto.alphabet.AlphabetCreationRequest;
import ir.tamin.finance.payment.rest.dto.alphabet.AlphabetUpdateRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AlphabetRestMapper {

    AlphabetCreationCommand toCommand(AlphabetCreationRequest alphabetCreationRequest);

    AlphabetUpdateCommand toCommand(AlphabetUpdateRequest alphabetUpdateRequest);
}
