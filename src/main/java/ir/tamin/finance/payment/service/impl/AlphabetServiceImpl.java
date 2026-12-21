package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.alphabet.AlphabetCreationCommand;
import ir.tamin.finance.payment.dto.alphabet.AlphabetResult;
import ir.tamin.finance.payment.dto.alphabet.AlphabetUpdateCommand;
import ir.tamin.finance.payment.entity.AlphabetEntity;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.AlphabetMapper;
import ir.tamin.finance.payment.repository.AlphabetRepository;
import ir.tamin.finance.payment.service.AlphabetService;
import ir.tamin.finance.payment.util.PriorityUtils;
import ir.tamin.finance.payment.util.SpecificationBuilderHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AlphabetServiceImpl implements AlphabetService {


    private final AlphabetRepository alphabetRepository;
    private final AlphabetMapper alphabetMapper;

    @Override
    public AlphabetResult getAlphabetById(Integer id) {
        return alphabetRepository.findById(id)
                .map(alphabetMapper::toResult)
                .orElseThrow(() -> new NotFoundException("alphabet.letter.id.not.found"));

    }

    @Override
    public AlphabetResult getAlphabetByCode(Integer code) {
        return alphabetRepository.findFirstByAlphabetCode(code)
                .map(alphabetMapper::toResult)
                .orElseGet(null);
    }

    @Override
    public List<AlphabetResult> getByAlphabetCodes(List<Integer> codes) {
        if (CollectionUtils.isEmpty(codes)) {
            throw new BadRequestException("alphabet.codes.must.not.be.empty");
        }
        return alphabetRepository.findAllByAlphabetCodeIn(codes)
                .stream()
                .map(alphabetMapper::toResult)
                .toList();
    }

    @Override
    public AlphabetResult createAlphabet(AlphabetCreationCommand alphabetCreationCommand) {
        PriorityUtils.checkPriorityValue(alphabetCreationCommand.priority());

        AlphabetEntity alphabetEntity = alphabetMapper.toEntity(alphabetCreationCommand);
        alphabetEntity = alphabetRepository.save(alphabetEntity);
        return alphabetMapper.toResult(alphabetEntity);
    }

    @Override
    public AlphabetResult updateAlphabet(Integer id, AlphabetUpdateCommand alphabetUpdateCommand) {
        AlphabetEntity alphabetEntity = alphabetRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("alphabet.letter.id.not.found"));
        Optional.ofNullable(alphabetUpdateCommand.alphabetCode())
                .ifPresent(alphabetEntity::setAlphabetCode);

        Optional.ofNullable(alphabetUpdateCommand.alphabetLetter())
                .ifPresent(alphabetEntity::setAlphabetLetter);

        Optional.ofNullable(alphabetUpdateCommand.priority())
                .map(PriorityUtils::checkPriorityValue)
                .ifPresent(alphabetEntity::setPriority);

        alphabetEntity = alphabetRepository.save(alphabetEntity);
        return alphabetMapper.toResult(alphabetEntity);
    }


    @Cacheable(
            value = CacheKeyConstants.ALPHABET_LETTER_CACHE_NAME,
            key = "#letter != null ? #letter : 'NULL_LETTER'",
            unless = "#result == null"
    )
    @Override
    public Optional<AlphabetResult> getAlphabetByAlphabetLetter(String letter) {
        return alphabetRepository.findByAlphabetLetter(letter)
                .map(alphabetMapper::toResult);
    }

    @Override
    public PagedResult<AlphabetResult> searchAlphabet(PagedCommand pagedCommand) {
        var specification = SpecificationBuilderHelper.<AlphabetEntity>buildSpecification(pagedCommand.filter());
        var pageRequest = SpecificationBuilderHelper.buildPageRequest(pagedCommand.sort(), pagedCommand.pageRequest());
        Page<AlphabetEntity> alphabetEntityPage = alphabetRepository.findAll(specification, pageRequest);
        return PagedResult
                .<AlphabetResult>builder()
                .total(alphabetEntityPage.getTotalElements())
                .list(alphabetEntityPage.getContent().stream()
                        .map(alphabetMapper::toResult).toList())
                .build();
    }
}
