package ir.tamin.finance.payment.rest.dto.alphabet;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AlphabetCreationRequest(
        @Min(value = 1, message = "alphabet.code.min.value")
        @Max(value = 100, message = "alphabet.code.max.value")
        Integer alphabetCode,
        @NotBlank(message = "alphabet.letter.not.be.empty")
        @Size(min = 1, max = 1, message = "alphabet.letter.size.not.valid")
        String alphabetLetter,
        @Min(value = 1, message = "alphabet.priority.min.value")
        @Max(value = 100, message = "alphabet.priority.code.max.value")
        Integer priority) {
}
