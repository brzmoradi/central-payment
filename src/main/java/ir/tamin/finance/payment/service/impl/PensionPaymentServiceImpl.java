package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.createlist.PensionPaymentGroupCreateCommand;
import ir.tamin.finance.payment.dto.payment.PensionPaymentCommand;
import ir.tamin.finance.payment.dto.payment.PensionPaymentReportByPersonCommand;
import ir.tamin.finance.payment.dto.payment.PensionPaymentReportByPersonResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.entity.PaymentStatesEntity;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.entity.ReferencedPaymentEntity;
import ir.tamin.finance.payment.enums.AccountType;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.PensionPaymentMapper;
import ir.tamin.finance.payment.repository.PaymentStatesRepository;
import ir.tamin.finance.payment.repository.PensionPaymentRepository;
import ir.tamin.finance.payment.service.AlphabetService;
import ir.tamin.finance.payment.service.PaymentReportByPersonService;
import ir.tamin.finance.payment.service.PaymentValidatorService;
import ir.tamin.finance.payment.service.PdfService;
import ir.tamin.finance.payment.service.PensionPaymentService;
import ir.tamin.finance.payment.service.group.CalculatePensionPaymentGroupService;
import ir.tamin.finance.payment.util.AccountTypeUtils;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static ir.tamin.finance.payment.constant.PdfConstants.BRANCH;
import static ir.tamin.finance.payment.constant.PdfConstants.BRANCH_AND_ALPHABET;
import static ir.tamin.finance.payment.constant.PdfConstants.PROVINCE;
import static ir.tamin.finance.payment.constant.PdfConstants.PROVINCE_AND_ALPHABET;

@RequiredArgsConstructor
@Service
public class PensionPaymentServiceImpl implements PensionPaymentService {

    private final PensionPaymentMapper pensionPaymentMapper;
    private final PensionPaymentRepository pensionPaymentRepository;
    private final PaymentStatesRepository paymentStatesRepository;
    private final PaymentValidatorService paymentValidatorService;
    private final AlphabetService alphabetService;
    private final CalculatePensionPaymentGroupService calculatePensionPaymentGroupService;
    private final PdfService pdfService;
    private final PaymentReportByPersonService<PensionPaymentReportByPersonCommand, PensionPaymentReportByPersonResult>
            paymentReportByPersonService;

    @Transactional
    @Override
    public PensionPaymentResult createPensionPayment(PensionPaymentCommand pensionPaymentCommand) {
        PensionPaymentEntity pensionPaymentEntity = pensionPaymentMapper.toEntity(pensionPaymentCommand);
        ReferencedPaymentEntity referencedPaymentEntity = paymentValidatorService.getAndValidateReferenced(pensionPaymentCommand);
        pensionPaymentEntity.setReferencedPayment(referencedPaymentEntity);
        setAlphabetCharacter(pensionPaymentEntity);
        setAccountType(pensionPaymentEntity);
        pensionPaymentEntity.setLastStatus(PaymentStatus.INIT);
        pensionPaymentEntity = pensionPaymentRepository.save(pensionPaymentEntity);
        paymentStatesRepository.save(PaymentStatesEntity.builder()
                .payment(pensionPaymentEntity)
                .status(PaymentStatus.INIT)
                .build());
        return pensionPaymentMapper.toResult(pensionPaymentEntity);
    }

    @Override
    public PensionPaymentResult getPensionPaymentById(Long id) {
        return pensionPaymentRepository.findById(id)
                .map(pensionPaymentMapper::toResult)
                .orElseThrow(() -> new NotFoundException("pension.payment.id.not.found"));
    }

    @Override
    public String generatePensionPaymentPdfByBankProvince(PensionPaymentGroupCreateCommand command) {
        var paymentList = calculatePensionPaymentGroupService.calculateByBankAndProvince(command);
        return pdfService.generatePaymentPdfByBankAndCustomField(paymentList, PROVINCE, PROVINCE,
                calculatePensionPaymentGroupService.getSystemType());
    }

    @Override
    public String generatePensionPaymentPdfByBankBranch(PensionPaymentGroupCreateCommand command) {
        var paymentList = calculatePensionPaymentGroupService.calculateByBankAndBranch(command);
        return pdfService.generatePaymentPdfByBankAndCustomField(paymentList, BRANCH, BRANCH,
                calculatePensionPaymentGroupService.getSystemType());
    }

    @Override
    public String generatePensionPaymentPdfByBankBranchAlphabet(PensionPaymentGroupCreateCommand command) {
        var paymentList = calculatePensionPaymentGroupService.calculateByBankAndBranchAndAlphabet(command);
        return pdfService.generatePaymentPdfByBankAndAlphabetAndCustomField(paymentList, BRANCH_AND_ALPHABET, BRANCH,
                calculatePensionPaymentGroupService.getSystemType());
    }

    @Override
    public String generatePensionPaymentPdfByBankProvinceAlphabet(PensionPaymentGroupCreateCommand command) {
        var paymentList = calculatePensionPaymentGroupService.calculateByBankAndProvinceAndAlphabet(command);
        return pdfService.generatePaymentPdfByBankAndAlphabetAndCustomField(paymentList, PROVINCE_AND_ALPHABET, PROVINCE,
                calculatePensionPaymentGroupService.getSystemType());
    }

    @Override
    public String generatePensionPaymentPdfByPeople(PensionPaymentGroupCreateCommand command) {
        var paymentList = calculatePensionPaymentGroupService.calculateByPeople(command);
        return pdfService.generatePensionPaymentsPdfByPeople(paymentList, calculatePensionPaymentGroupService.getSystemType());
    }

    @Override
    public PagedResult<PensionPaymentReportByPersonResult> getDetailedReportByPerson(PensionPaymentReportByPersonCommand
                                                                                             requestCommand,
                                                                                     PageRequest pageRequest) {
        return paymentReportByPersonService.getReport(requestCommand, pageRequest);
    }

    private void setAlphabetCharacter(PensionPaymentEntity pensionPaymentEntity) {
        if (StringUtils.isEmpty(pensionPaymentEntity.getLastName())) {
            return;
        }
        char c = pensionPaymentEntity.getLastName().charAt(0);
        alphabetService.getAlphabetByAlphabetLetter(String.valueOf(c))
                .ifPresent(letterResult -> pensionPaymentEntity.setAlphabetCode(letterResult.alphabetCode()));
    }

    private void setAccountType(PensionPaymentEntity pensionPaymentEntity) {
        if (StringUtils.isEmpty(pensionPaymentEntity.getAccountNumber())) {
            return;
        }
        AccountType accountType = AccountTypeUtils.detectAccountType(pensionPaymentEntity.getAccountNumber());
        pensionPaymentEntity.setAccountType(accountType);
    }

    private void validatePensionPaymentGroup(PensionPaymentCommand command) {
        if (command.getPaymentSource()==null || command.getPaymentSource().equals(PaymentSourceEnum.BANK)) {
            if (command.getBankCode()==null || command.getBankCode().trim().isEmpty()) {
                throw new BadRequestException("bankCode.must.not.be.empty");
            }
        }
    }

}
