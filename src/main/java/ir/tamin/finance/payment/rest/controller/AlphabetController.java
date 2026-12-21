package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.alphabet.AlphabetCreationCommand;
import ir.tamin.finance.payment.dto.alphabet.AlphabetResult;
import ir.tamin.finance.payment.dto.alphabet.AlphabetUpdateCommand;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.alphabet.AlphabetCreationRequest;
import ir.tamin.finance.payment.rest.dto.alphabet.AlphabetUpdateRequest;
import ir.tamin.finance.payment.rest.mapper.AlphabetRestMapper;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.AlphabetService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ir.tamin.finance.payment.constant.Messages.ALPHABET_CREATION_SUCCESSFULLY_MESSAGE;

@RestController
@RequestMapping(value = "/${central-payment.version}/alphabets")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class AlphabetController {

    private final AlphabetRestMapper alphabetRestMapper;
    private final AlphabetService alphabetService;
    private final MessageResourceHelper messageResourceHelper;
    private final PagedRestMapper pagedRestMapper;


    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping("/{id}")
    public ApiResponse<AlphabetResult> get(@PathVariable Integer id) {
        AlphabetResult alphabetResult = alphabetService.getAlphabetById(id);
        return ApiResponse.ok(alphabetResult);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER})
    @PostMapping
    public ApiResponse<AlphabetResult> create(@RequestBody @Valid AlphabetCreationRequest alphabetCreationRequest) {
        AlphabetCreationCommand creationCommand = alphabetRestMapper.toCommand(alphabetCreationRequest);
        AlphabetResult alphabetResult = alphabetService.createAlphabet(creationCommand);
        return ApiResponse.created(alphabetResult, messageResourceHelper.getMessage(ALPHABET_CREATION_SUCCESSFULLY_MESSAGE));
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER})
    @PutMapping("/{id}")
    public ApiResponse<AlphabetResult> update(@PathVariable Integer id, @RequestBody @Valid AlphabetUpdateRequest alphabetUpdateRequest) {
        AlphabetUpdateCommand updateCommand = alphabetRestMapper.toCommand(alphabetUpdateRequest);
        AlphabetResult alphabetResult = alphabetService.updateAlphabet(id, updateCommand);
        return ApiResponse.ok(alphabetResult);
    }

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping("/search")
    public ApiResponse<PagedResult<AlphabetResult>> search(@ModelAttribute PagedRequest request) {
        return ApiResponse.ok(alphabetService.searchAlphabet(pagedRestMapper.toCommand(request)));
    }

}
