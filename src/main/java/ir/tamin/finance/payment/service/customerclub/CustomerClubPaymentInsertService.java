package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentCommand;
import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.customerclub.CustomerClubPaymentCreateCommandMapper;
import ir.tamin.finance.payment.repository.CustomerClubRepository;
import ir.tamin.finance.payment.repository.PaymentStatesRepository;
import ir.tamin.finance.payment.service.AlphabetService;
import ir.tamin.finance.payment.service.PaymentValidatorService;
import ir.tamin.finance.payment.service.abstraction.impl.AbstractPaymentInsertService;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentInsertService extends AbstractPaymentInsertService<CustomerClubPaymentCommand, CustomerClubPaymentEntity> {
    public CustomerClubPaymentInsertService(PaymentValidatorService paymentValidatorService,
                                            AlphabetService alphabetService,
                                            PaymentStatesRepository paymentStatesRepository,
                                            CustomerClubRepository repository,
                                            CustomerClubPaymentCreateCommandMapper mapper) {
        super(paymentValidatorService, alphabetService, paymentStatesRepository, repository, mapper);
    }

    @Override
    protected SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }

    @Override
    protected void validateCommand(CustomerClubPaymentCommand command) {
        super.validateCommand(command);
        if (command.getApplicationType() == null) {
            throw new BadRequestException("payment.input.application.type.not.be.empty");
        }
    }
}
