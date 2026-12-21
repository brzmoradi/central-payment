package ir.tamin.finance.payment.service.impl.notify;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.notify.CreateNotifyActionCommand;
import ir.tamin.finance.payment.dto.notify.NotifyActionResult;
import ir.tamin.finance.payment.dto.notify.UpdateLastCursorIdCommand;
import ir.tamin.finance.payment.entity.notify.NotifyActionEntity;
import ir.tamin.finance.payment.enums.NotifyStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.NotifyActionMapper;
import ir.tamin.finance.payment.repository.notify.NotifyActionRepository;
import ir.tamin.finance.payment.service.notify.NotifyActionService;
import ir.tamin.finance.payment.util.SpecificationBuilderHelper;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NotifyActionServiceImpl implements NotifyActionService {

    private final NotifyActionRepository notifyActionRepository;
    private final NotifyActionMapper notifyActionMapper;

    @Transactional
    @Override
    public NotifyActionResult createNotifyAction(CreateNotifyActionCommand createNotifyActionCommand) {
        NotifyActionEntity createEntity = notifyActionMapper.toCreateEntity(createNotifyActionCommand);
        createEntity.setNotifyStatus(NotifyStatus.PENDING);
        createEntity.setRetryCount(0);
        createEntity.setTotalFailed(0);
        createEntity.setTotalSent(0);
        NotifyActionEntity savedEntity = notifyActionRepository.save(createEntity);
        return notifyActionMapper.toResult(savedEntity);
    }

    @Override
    public PagedResult<NotifyActionResult> findAll(SystemTypeEnum systemType, PagedCommand pagedCommand) {
        var specification = SpecificationBuilderHelper.<NotifyActionEntity>buildSpecification(pagedCommand.filter());
        var pageRequest = SpecificationBuilderHelper.buildPageRequest(pagedCommand.sort(), pagedCommand.pageRequest());

        Specification<NotifyActionEntity> staticSpec =
                (root, query, cb) -> {
                    Predicate p1 = cb.equal(root.get("systemType").get("systemType"), systemType);
                    Predicate p2 = cb.isTrue(root.get("active"));
                    return cb.and(p1, p2);
                };

        if (specification != null) {
            staticSpec = staticSpec.and(specification);
        }

        var notifyActionEntities = notifyActionRepository.findAll(specification, pageRequest);
        return PagedResult.create(notifyActionEntities, notifyActionMapper::toResult);
    }

    @Override
    public NotifyActionResult updateLastCursorId(Long id, UpdateLastCursorIdCommand updateLastCursorIdCommand) {
        var notifyActionEntity = notifyActionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("notify.action.id.not.found"));
        Optional.ofNullable(updateLastCursorIdCommand)
                .ifPresent(command -> notifyActionEntity.setLastCursorId(command.lastCursorId()));
        notifyActionRepository.save(notifyActionEntity);
        return notifyActionMapper.toResult(notifyActionEntity);
    }
}
