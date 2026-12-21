package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.AggregatedPaymentQueryFileBankCommand;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.QueryPaymentsConditionForCreateFileCommand;
import ir.tamin.finance.payment.dto.file.StatusAndNationalityConditionDto;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.mapper.QueryPaymentsConditionForCreateFileMapper;
import ir.tamin.finance.payment.repository.PaymentAggregatedQueryFileBankRepository;
import ir.tamin.finance.payment.repository.PaymentQueryFileBankRepository;
import ir.tamin.finance.payment.service.BankService;
import ir.tamin.finance.payment.service.PaymentGroupNationalityCountService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.CalculatePaymentGroupForPaymentFileAbstractService;
import ir.tamin.finance.payment.service.abstraction.GenerateAndSaveFileAbstractService;
import ir.tamin.finance.payment.service.file.BankFileStrategyFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.Objects;
import java.util.stream.Stream;

@RequiredArgsConstructor
@Slf4j
public abstract class GenerateAndSaveFileAbstractServiceImpl implements GenerateAndSaveFileAbstractService {

    private final BankFileStrategyFactory bankFileStrategyFactory;
    private final PaymentGroupService paymentGroupService;
    private final PaymentQueryFileBankRepository repository;
    private final PaymentAggregatedQueryFileBankRepository aggregatedQueryFileBankRepository;
    private final CalculatePaymentGroupForPaymentFileAbstractService calculatePaymentGroupForPaymentFileAbstractService;
    private final PaymentGroupNationalityCountService paymentGroupNationalityCountService;
    private final BankService bansService;
    private final SystemTypeService systemTypeService;
    private final QueryPaymentsConditionForCreateFileMapper queryPaymentsConditionForCreateFileMapper;


    @Transactional(readOnly = true)
    @Override
    public GeneratedFileDTO generate(Long groupId, BankFileHandleType bankFileType, FileTypeEnum exportFileStrategy) {
        var paymentGroupResult = paymentGroupService.getPaymentGroupById(groupId);
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());

        if (!paymentGroupResult.getSystem().systemType().equals(systemTypeResult.systemType())){
            throw new UnAuthorizedSystemTypeException();
        }

        var strategy = bankFileStrategyFactory.getStrategy(bankFileType, exportFileStrategy);

        var dto = new StatusAndNationalityConditionDto();
        dto.setLastStatusNotIn(PaymentStatus.fromCategory(PaymentStatus.Category.FAILED));

        if (exportFileStrategy.equals(FileTypeEnum.PAYMENT_FILE)) {
            var result = calculatePaymentGroupForPaymentFileAbstractService.calculatePaymentGroupForPaymentFile(groupId);
            var headerGenerated = strategy.generateSummaryLine(result);


            if (Objects.isNull(paymentGroupResult.getAggregateAccountSetting())) {
                try (Stream<PaymentQueryBankFileDTO> paymentStream =
                             repository.getAsStream(paymentGroupResult.getSystem().systemType(), paymentGroupResult.getId(), dto)) {

                    var generatedFileDTO = strategy.write(paymentStream.map(strategy.getMapper()).iterator(), headerGenerated);

                    return generatedFileDTO;
                } catch (Exception e) {
                    log.error("error in generate payment file", e);
                    throw new IllegalStateException(e);
                }
            } else {
                var aggregateAccountSetting = paymentGroupResult.getAggregateAccountSetting();
                dto.setLastStatusNotIn(PaymentStatus.fromCategory(PaymentStatus.Category.FAILED));
                try (Stream<PaymentQueryBankFileDTO> paymentStream =
                             aggregatedQueryFileBankRepository.getAsStream(paymentGroupResult.getId(), dto,
                                     new AggregatedPaymentQueryFileBankCommand(
                                             aggregateAccountSetting.getNationalIdentityNumber(),
                                             aggregateAccountSetting.getAccountNumber(),
                                             aggregateAccountSetting.getTitle(),
                                             paymentGroupResult.getPaymentAggregationType()))) {
                    var generatedFileDTO = strategy.write(paymentStream.map(strategy.getMapper()).iterator(), headerGenerated);
                    return generatedFileDTO;
                } catch (Exception e) {
                    log.error("error in generate payment file", e);
                    throw new IllegalStateException(e);
                }
            }
        } else if (exportFileStrategy.equals(FileTypeEnum.CONTROL_IRANIAN_FILE) || exportFileStrategy.equals(FileTypeEnum.CONTROL_NON_IRANIAN_FILE)) {
            if (exportFileStrategy.equals(FileTypeEnum.CONTROL_IRANIAN_FILE)) {
                checkExistNationality(groupId, exportFileStrategy);
                dto.setNationality(NationalityEnum.IRANIAN);
            } else {
                checkExistNationality(groupId, exportFileStrategy);
                dto.setNationality(NationalityEnum.FOREIGN);
            }
            if (Objects.isNull(paymentGroupResult.getAggregateAccountSetting()))
                try (Stream<PaymentQueryBankFileDTO> paymentStream =
                             repository.getAsStream(paymentGroupResult.getSystem().systemType(), paymentGroupResult.getId(), dto)) {
                    return strategy.write(paymentStream.map(strategy.getMapper()).iterator(), null);
                } catch (Exception e) {
                    log.error("error in generate control file", e);
                    throw new IllegalStateException(e);
                }
            else {
                var aggregateAccountSetting = paymentGroupResult.getAggregateAccountSetting();
                try (Stream<PaymentQueryBankFileDTO> stream = aggregatedQueryFileBankRepository.getAsStream(groupId, dto, new AggregatedPaymentQueryFileBankCommand(
                        aggregateAccountSetting.getNationalIdentityNumber(),
                        aggregateAccountSetting.getAccountNumber(),
                        aggregateAccountSetting.getTitle(),
                        paymentGroupResult.getPaymentAggregationType()))) {
                    var generatedFileDTO = strategy.write(stream.map(strategy.getMapper()).iterator(), null);
                    return generatedFileDTO;
                } catch (Exception e) {
                    log.error("error in generate control file", e);
                    throw new IllegalStateException(e);
                }
            }
        } else {
            throw new BadRequestException("export.type.not.handled");
        }
    }

    @Transactional(readOnly = true)
    @Override
    public GeneratedFileDTO generate(QueryPaymentsConditionForCreateFileCommand command) {
        if (command.getEffectivePersianDate() == null && command.getPeriodPersianMonthDate() == null) {
            throw new BadRequestException("effective.date.or.period.date.mandatory");
        }
        if (command.getBankId() == null) {
            throw new BadRequestException("bank.id.mandatory");
        }
        if (command.getFileType() == null) {
            throw new BadRequestException("file.type.is.not.valid");
        }

        var bankResult = bansService.getBankById(command.getBankId());
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());

        var strategy = bankFileStrategyFactory.getStrategy(bankResult.bankFileHandleType(),
                command.getFileType());

        var dto = queryPaymentsConditionForCreateFileMapper.map(command);
        try (Stream<PaymentQueryBankFileDTO> stream =
                     repository.getAsStream(systemTypeResult.id(), systemTypeResult.systemType(), PaymentStatus.INIT, dto)) {
            try {
                return strategy.write(stream.map(strategy.getMapper()).iterator(), null);
            } catch (IOException e) {
                log.error("error in generate control file", e);
                throw new IllegalStateException(e);
            }
        }
    }

    private FileTypeEnum getFileType(String nationalityCode) {
        NationalityEnum nationality = NationalityEnum.get(nationalityCode);
        if (nationality.equals(NationalityEnum.IRANIAN)) {
            return FileTypeEnum.CONTROL_IRANIAN_FILE;
        } else return FileTypeEnum.CONTROL_NON_IRANIAN_FILE;
    }

    private void checkExistNationality(Long paymentGroupId, FileTypeEnum fileTypeEnum) {
        var nationalityPaymentGroupResult = paymentGroupNationalityCountService.getCount(paymentGroupId, fileTypeEnum, getSystemType());
        if (nationalityPaymentGroupResult.count() == 0) {
            throw new BadRequestException("payment.group.is.not.nationality");
        }
    }

    public abstract SystemTypeEnum getSystemType();
}
