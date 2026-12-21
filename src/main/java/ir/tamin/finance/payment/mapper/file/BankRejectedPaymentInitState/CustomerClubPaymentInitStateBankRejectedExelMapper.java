package ir.tamin.finance.payment.mapper.file.BankRejectedPaymentInitState;

import ir.tamin.finance.payment.dto.file.exel.BankRejectedCustomerClubPaymentToExelReportDTO;
import ir.tamin.finance.payment.dto.file.exel.BankRejectedPensionPaymentToExelReportDTO;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public abstract class CustomerClubPaymentInitStateBankRejectedExelMapper
        implements BankRejectedPaymentInitStateMapper<CustomerClubPaymentResult, BankRejectedCustomerClubPaymentToExelReportDTO> {


    @Override
    @Mapping(target = "bankName", source = "bank.title")
    @Mapping(target = "nationality", source = "nationality.title")
    public abstract BankRejectedCustomerClubPaymentToExelReportDTO map(CustomerClubPaymentResult result);

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }


}
