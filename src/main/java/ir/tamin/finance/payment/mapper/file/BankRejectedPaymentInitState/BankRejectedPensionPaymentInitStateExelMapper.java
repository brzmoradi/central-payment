package ir.tamin.finance.payment.mapper.file.BankRejectedPaymentInitState;

import ir.tamin.finance.payment.dto.file.exel.BankRejectedPensionPaymentToExelReportDTO;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public abstract class BankRejectedPensionPaymentInitStateExelMapper
        implements BankRejectedPaymentInitStateMapper<PensionPaymentResult, BankRejectedPensionPaymentToExelReportDTO> {


    @Override
    @Mapping(target = "bankName", source = "bank.title")
    @Mapping(target = "nationality", source = "nationality.title")
    public abstract BankRejectedPensionPaymentToExelReportDTO map(PensionPaymentResult result);

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }


}
