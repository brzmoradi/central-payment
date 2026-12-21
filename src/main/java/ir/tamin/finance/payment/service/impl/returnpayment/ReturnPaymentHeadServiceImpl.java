package ir.tamin.finance.payment.service.impl.returnpayment;

import ir.tamin.finance.payment.dto.returnedpayment.ReturnPaymentDetailStatusDTO;
import ir.tamin.finance.payment.dto.returnedpayment.ReturnStatusWrapperDTO;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadCreationCommand;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadResult;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadUpdateStatusCommand;
import ir.tamin.finance.payment.entity.ReturnPaymentHeadEntity;
import ir.tamin.finance.payment.enums.PublishStatus;
import ir.tamin.finance.payment.enums.ReturnStatus;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.returnpayment.ReturnPaymentHeadMapper;
import ir.tamin.finance.payment.repository.ReturnPaymentDetailQueryDslRepository;
import ir.tamin.finance.payment.repository.ReturnPaymentHeadRepository;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentHeadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReturnPaymentHeadServiceImpl implements ReturnPaymentHeadService {

    private final ReturnPaymentHeadRepository repository;
    private final ReturnPaymentHeadMapper mapper;
    private final ReturnPaymentDetailQueryDslRepository returnPaymentDetailQueryDslRepository;

    @Override
    public ReturnPaymentHeadResult create(ReturnPaymentHeadCreationCommand command) {
        ReturnPaymentHeadEntity entity = mapper.toEntity(command);
        entity.setReturnStatus(ReturnStatus.INIT);
        entity.setCountProcessedDetail(0L);
        ReturnPaymentHeadEntity savedEntity = repository.save(entity);
        return mapper.toResult(savedEntity);
    }

    @Transactional
    @Override
    public ReturnPaymentHeadResult update(Long id, ReturnPaymentHeadUpdateStatusCommand command) {
        ReturnPaymentHeadEntity entity = repository.findById(id)
                .orElseThrow(() -> new BadRequestException("return.payment.head.not.found"));

        Optional.ofNullable(command.getReturnStatus()).ifPresent(entity::setReturnStatus);
        Optional.ofNullable(command.getProcessingStartedAt()).ifPresent(entity::setProcessingStartedAt);
        Optional.ofNullable(command.getProcessingEndedAt()).ifPresent(entity::setProcessingEndedAt);
        Optional.ofNullable(command.getCountProcessedDetail()).ifPresent(entity::setCountProcessedDetail);

        return mapper.toResult(repository.save(entity));
    }

    @Override
    public ReturnStatusWrapperDTO getReturnStatus(Long id) {
        var detailStatus = returnPaymentDetailQueryDslRepository.getDetailStatus(id);

        long totalCount = detailStatus.stream()
                .mapToLong(ReturnPaymentDetailStatusDTO::getCount)
                .sum();

        long sentCount = countByStatus(detailStatus, PublishStatus.SENT);
        long failedCount = countByStatus(detailStatus, PublishStatus.FAILED);

        if (sentCount == totalCount) {
            return new ReturnStatusWrapperDTO(ReturnStatus.SUCCESS, sentCount);
        }

        if (failedCount == totalCount) {
            return new ReturnStatusWrapperDTO(ReturnStatus.FAILED, 0L);
        }

        if (sentCount + failedCount == totalCount) {
            return new ReturnStatusWrapperDTO(ReturnStatus.PARTIAL, sentCount);
        }

        return new ReturnStatusWrapperDTO(ReturnStatus.PROCESSING, 0L);

    }


    private long countByStatus(
            List<ReturnPaymentDetailStatusDTO> statuses,
            PublishStatus status
    ) {
        return statuses.stream()
                .filter(x -> x.getStatus() == status)
                .mapToLong(ReturnPaymentDetailStatusDTO::getCount)
                .sum();
    }
}
