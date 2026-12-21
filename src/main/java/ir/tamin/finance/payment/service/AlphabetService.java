package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.alphabet.AlphabetCreationCommand;
import ir.tamin.finance.payment.dto.alphabet.AlphabetResult;
import ir.tamin.finance.payment.dto.alphabet.AlphabetUpdateCommand;

import java.util.List;
import java.util.Optional;

public interface AlphabetService {

    AlphabetResult getAlphabetById(Integer id);
    AlphabetResult getAlphabetByCode(Integer code);

    List<AlphabetResult> getByAlphabetCodes(List<Integer> codes);

    AlphabetResult createAlphabet(AlphabetCreationCommand alphabetCreationCommand);

    Optional<AlphabetResult> getAlphabetByAlphabetLetter(String letter);

    AlphabetResult updateAlphabet(Integer id, AlphabetUpdateCommand alphabetUpdateCommand);

    PagedResult<AlphabetResult> searchAlphabet(PagedCommand pagedCommand);

}
