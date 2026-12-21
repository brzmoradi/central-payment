package ir.tamin.finance.payment.dto.file.bank.refah;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder(value = {"accountNumber", "nationalCode", "amount", "periodPersianMonthDate", "accountType", "alphabetCode", "pensionerNumber", "branchCode", "id", "nationalityCode", "fatherName", "lastName", "firstName"})
public class RefahBankControlIranianDTO {
    @JsonProperty("SHOMAREHESAB")
    private String accountNumber;
    @JsonProperty("CODEMELI")
    private String nationalCode;
    @JsonProperty("MABLAGH")
    private Long amount;
    @JsonProperty("DOREPARDAKHT")
    private String periodPersianMonthDate;
    @JsonProperty("NOEHESAB")
    private String accountType;
    @JsonProperty("ALEPHBA")
    private String alphabetCode;
    @JsonProperty("SHOMAREMOSTAMERI")
    private String pensionerNumber;
    @JsonProperty("CODESHOBE")
    private String branchCode;
    @JsonProperty("ID")
    private String id;
    @JsonProperty("CODEMELIAT")
    private String nationalityCode;
    @JsonProperty("FATHERNAME")
    private String fatherName;
    @JsonProperty("LASTNAME")
    private String lastName;
    @JsonProperty("FIRSTNAME")
    private String firstName;
}
