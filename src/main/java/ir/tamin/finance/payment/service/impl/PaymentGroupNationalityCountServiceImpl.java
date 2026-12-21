package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.dto.NationalityPaymentGroupResult;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.repository.PaymentGroupNationalityCountRepository;
import ir.tamin.finance.payment.service.FileTypeNationalityService;
import ir.tamin.finance.payment.service.NationalityService;
import ir.tamin.finance.payment.service.PaymentGroupNationalityCountService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentGroupNationalityCountServiceImpl implements PaymentGroupNationalityCountService {

    private final PaymentGroupNationalityCountRepository paymentGroupNationalityCountRepository;
    private final NationalityService nationalityService;
    private final PaymentGroupService paymentGroupService;
    private final FileTypeNationalityService fileTypeNationalityService;

    @Override
    public NationalityPaymentGroupResult getCount(Long paymentGroupId, FileTypeEnum fileType, SystemTypeEnum systemType) {
        NationalityEnum nationalityEnum = fileTypeNationalityService.getNationalityFromFileType(fileType);
        if (paymentGroupId == null) {
            throw new BadRequestException("payment.group.id.not.be.null");
        }

        var paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);

        if (!paymentGroupResult.getSystem().systemType().equals(systemType)) {
            throw new UnAuthorizedSystemTypeException();
        }

        var count = paymentGroupNationalityCountRepository.count(paymentGroupResult.getId(),
                nationalityEnum,
                null,
                PaymentStatus.fromCategory(PaymentStatus.Category.FAILED));

        var nationalityResult = nationalityService.get(nationalityEnum.getValue());
        return new NationalityPaymentGroupResult(count, paymentGroupId, nationalityResult);
    }
}
