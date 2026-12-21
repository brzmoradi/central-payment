package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.alphabet.AlphabetCreationCommand;
import ir.tamin.finance.payment.dto.alphabet.AlphabetResult;
import ir.tamin.finance.payment.entity.AlphabetEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AlphabetMapper  {
    AlphabetEntity toEntity(AlphabetCreationCommand creationCommand);
    AlphabetResult toResult(AlphabetEntity alphabetEntity);
}
