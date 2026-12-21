package ir.tamin.finance.payment.service.impl;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.PathBuilder;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.rejectedpayment.CreateRejectedPaymentResult;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCalculateDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCreationCommand;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentResult;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadCreationCommand;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadResult;
import ir.tamin.finance.payment.entity.RejectedPaymentEntity;
import ir.tamin.finance.payment.enums.RejectionStatus;
import ir.tamin.finance.payment.enums.ReturnStage;
import ir.tamin.finance.payment.enums.ReturnType;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.mapper.RejectedPaymentMapper;
import ir.tamin.finance.payment.mapper.processor.RejectedPaymentProcessorMapper;
import ir.tamin.finance.payment.repository.RejectedPaymentRepository;
import ir.tamin.finance.payment.repository.ReturnPaymentDetailQueryDslRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.RejectedPaymentService;
import ir.tamin.finance.payment.service.RemovePaymentService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.processor.RejectedPaymentRepositoryProcessor;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentHeadService;
import ir.tamin.finance.payment.util.QueryDslFilterConverter;
import ir.tamin.finance.payment.util.QueryDslSortConverter;
import ir.tamin.springframework.security.tokencontext.TokenContext;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.beans.Introspector;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@RequiredArgsConstructor
public abstract class RejectedPaymentAbstractServiceImpl<D extends RejectedPaymentDTO, R extends RejectedPaymentResult> implements RejectedPaymentService<R> {

    private static final Set<String> ALLOWED_SORT_PROPERTIES =
            Set.of("payment.amount", "createdDate", "rejectType", "payment.id", "paymentGroup.id", "rejectStatus", "rejectReasonType");

    private final RejectedPaymentRepository rejectedPaymentRepository;
    private final RejectedPaymentMapper rejectedPaymentMapper;
    private final SystemTypeService systemTypeService;
    private final PaymentGroupService paymentGroupService;
    private final RemovePaymentService removePaymentService;
    private final TokenContext tokenContext;
    private final ReturnPaymentHeadService returnPaymentHeadService;
    private final ReturnPaymentDetailQueryDslRepository returnPaymentDetailQueryDslRepository;

    private final RejectedPaymentProcessorMapper<D, R> rejectedPaymentProcessorMapper;

    private final RejectedPaymentRepositoryProcessor<D> rejectedPaymentRepositoryProcessor;

    @Override
    public CreateRejectedPaymentResult createRejectedPayment(RejectedPaymentCreationCommand cmd) {
        var systemTypeResult = systemTypeService.getSystemTypeById(cmd.getSystemTypeId());
        if (!systemTypeResult.systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }
        if (rejectedPaymentRepository.existsByPayment_IdAndPaymentGroup_IdAndRejectTypeAndRejectStatus(
                cmd.getPaymentId(),
                cmd.getPaymentGroupId(),
                cmd.getRejectType(),
                RejectionStatus.PENDING)) {
            throw new BadRequestException("rejected.payment.already.exist", cmd.getPaymentId());
        }

        var rejectedPayment = rejectedPaymentMapper.toEntity(cmd);
        rejectedPayment.setRejectStatus(RejectionStatus.PENDING);
        RejectedPaymentEntity rejectedPaymentEntity = rejectedPaymentRepository.save(rejectedPayment);

        ir.tamin.finance.payment.mapper.abstraction.RejectedPaymentMapper<D, R> mapper = rejectedPaymentProcessorMapper.getMapper(systemTypeResult.systemType());

        return new CreateRejectedPaymentResult(rejectedPaymentEntity.getId());
    }

    @Override
    public PagedResult<R> search(PagedCommand cmd) {
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());
        if (!systemTypeResult.systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }
        var repository = rejectedPaymentRepositoryProcessor.getRepository(getSystemType());
        var paymentPathBuilder = new PathBuilder<>(RejectedPaymentEntity.class, Introspector.decapitalize(RejectedPaymentEntity.class.getSimpleName()));
        var predicate = QueryDslFilterConverter.toPredicate(cmd.filter(), paymentPathBuilder);
        var paymentGroupIsNullPredicate = paymentPathBuilder.get("paymentGroup").get("id", Long.class).isNull();

        var orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(cmd.sort(), paymentPathBuilder, ALLOWED_SORT_PROPERTIES);
        var rejectedPaymentsPage = repository.get(systemTypeResult.id(), paymentGroupIsNullPredicate.and(predicate), orderSpecifiers, cmd.pageRequest());
        var mapper = rejectedPaymentProcessorMapper.getMapper(systemTypeResult.systemType());
        return PagedResult.<R>builder()
                .list(rejectedPaymentsPage.getContent().stream().map(mapper::map).toList())
                .total(rejectedPaymentsPage.getTotalElements())
                .build();

    }

    @Override
    public PagedResult<R> searchWithGroupId(Long paymentGroupId, PagedCommand cmd) {
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());
        if (!systemTypeResult.systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }

        paymentGroupService.getPaymentGroupById(paymentGroupId);

        BooleanBuilder finalPredicate = new BooleanBuilder();

        var repository = rejectedPaymentRepositoryProcessor.getRepository(getSystemType());
        var paymentPathBuilder = new PathBuilder<>(RejectedPaymentEntity.class, Introspector.decapitalize(RejectedPaymentEntity.class.getSimpleName()));
        var predicate = QueryDslFilterConverter.toPredicate(cmd.filter(), paymentPathBuilder);
        BooleanExpression paymentGroupEquality = paymentPathBuilder.get("paymentGroup").get("id", Long.class).eq(paymentGroupId);
        finalPredicate = finalPredicate.and(paymentGroupEquality);
        if (predicate != null) {
            finalPredicate = finalPredicate.and(predicate);
        }
        var orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(cmd.sort(), paymentPathBuilder, ALLOWED_SORT_PROPERTIES);
        var rejectedPaymentsPage = repository.get(systemTypeResult.id(), finalPredicate, orderSpecifiers, cmd.pageRequest());
        var mapper = rejectedPaymentProcessorMapper.getMapper(systemTypeResult.systemType());
        return PagedResult.<R>builder()
                .list(rejectedPaymentsPage.getContent().stream().map(mapper::map).toList())
                .total(rejectedPaymentsPage.getTotalElements())
                .build();
    }

    @Override
    public RejectedPaymentCalculateDTO calculationRejectedPayment(Long paymentGroupId, PagedCommand cmd) {
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());
        if (!systemTypeResult.systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }
        paymentGroupService.getPaymentGroupById(paymentGroupId);
        var repository = rejectedPaymentRepositoryProcessor.getRepository(getSystemType());
        var paymentPathBuilder = new PathBuilder<>(RejectedPaymentEntity.class, Introspector.decapitalize(RejectedPaymentEntity.class.getSimpleName()));
        var predicate = QueryDslFilterConverter.toPredicate(cmd.filter(), paymentPathBuilder);

        return repository.calculateByGroupId(systemTypeResult.id(), paymentGroupId, predicate);
    }

    @Override
    public RejectedPaymentCalculateDTO calculationRejectedPayment(PagedCommand cmd) {

        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());
        if (!systemTypeResult.systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }
        var repository = rejectedPaymentRepositoryProcessor.getRepository(getSystemType());
        var paymentPathBuilder = new PathBuilder<>(RejectedPaymentEntity.class, Introspector.decapitalize(RejectedPaymentEntity.class.getSimpleName()));
        var paymentGroupIsNullPredicate = paymentPathBuilder.get("paymentGroup").get("id", Long.class).isNull();

        var predicate = QueryDslFilterConverter.toPredicate(cmd.filter(), paymentPathBuilder);
        return repository.calculate(systemTypeResult.id(), paymentGroupIsNullPredicate.and(predicate));

    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public void approveRejectedPaymentWithNoGroup(List<Long> rejectedPaymentIds) {
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());

        if (!systemTypeResult.systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }

        if (CollectionUtils.isEmpty(rejectedPaymentIds)) {
            throw new BadRequestException("rejected.payment.ids.not.be.empty");
        }

        if (rejectedPaymentIds.size() > 10) {
            throw new BadRequestException("rejected.payment.ids.selected.is.bigger.than.10");
        }

        long countInPending = rejectedPaymentRepository
                .countByIdInAndSystemType_IdAndRejectStatusAndPaymentGroup_IdIsNull(rejectedPaymentIds,
                        systemTypeResult.id(),
                        RejectionStatus.PENDING);

        if (countInPending != rejectedPaymentIds.size()) {
            throw new BadRequestException("rejected.payment.not.in.pending.status");
        }

        var rejectedPaymentEntities = rejectedPaymentRepository.findAllById(rejectedPaymentIds);

        for (var rejectedPayment : rejectedPaymentEntities) {
            removePaymentService.changePaymentState(rejectedPayment.getPayment().getId(), rejectedPayment.getRejectType().getPaymentStatus());
        }
        ReturnPaymentHeadResult returnPaymentHeadResult = returnPaymentHeadService.create(ReturnPaymentHeadCreationCommand.builder()
                .systemTypeId(systemTypeResult.id())
                .returnType(ReturnType.REJECT)
                .countDetail((long) rejectedPaymentEntities.size())
                .build());
        int countEffected = returnPaymentDetailQueryDslRepository.insertReturnPaymentDetailRejected(rejectedPaymentIds, RejectionStatus.PENDING, returnPaymentHeadResult.getId(), systemTypeResult.id());
        var currentUser = tokenContext.getCurrentUser();
        int updatedCount = rejectedPaymentRepository.updateRejectStatusByIds(rejectedPaymentIds, RejectionStatus.APPROVED, ReturnStage.BEFORE_CHEQUE_ISSUED, currentUser.getUsername(), LocalDateTime.now());
        if (updatedCount != rejectedPaymentIds.size() || countEffected != rejectedPaymentIds.size()) {
            throw new BadRequestException("rejected.payment.not.updated");
        }
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    @Override
    public void removeRejectedPaymentWithNoGroup(List<Long> ids) {
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());

        if (!systemTypeResult.systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }

        if (CollectionUtils.isEmpty(ids)) {
            throw new BadRequestException("rejected.payment.ids.not.be.empty");
        }

        if (ids.size() > 10) {
            throw new BadRequestException("rejected.payment.ids.selected.is.bigger.than.10");
        }

        long countInPending = rejectedPaymentRepository
                .countByIdInAndSystemType_IdAndRejectStatusAndPaymentGroup_IdIsNull(ids,
                        systemTypeResult.id(),
                        RejectionStatus.PENDING);

        if (countInPending != ids.size()) {
            throw new BadRequestException("rejected.payment.not.in.pending.status");
        }
        var currentUser = tokenContext.getCurrentUser();
        int updatedCount = rejectedPaymentRepository.updateRejectStatusByIds(ids, RejectionStatus.REJECTED, null, currentUser.getUsername(), LocalDateTime.now());

        if (updatedCount != ids.size()) {
            throw new BadRequestException("rejected.payment.not.updated");
        }
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public void setStatus(Long id, RejectionStatus rejectionStatus, ReturnStage returnStage) {

        RejectedPaymentEntity rejectedPaymentEntity = rejectedPaymentRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("rejected.payment.not.found", id));

        rejectedPaymentEntity.setRejectStatus(rejectionStatus);
        rejectedPaymentEntity.setDecidedBy(tokenContext.getCurrentUser().getUsername());
        rejectedPaymentEntity.setDecidedDate(LocalDateTime.now());
        rejectedPaymentEntity.setReturnStage(returnStage);
        rejectedPaymentRepository.save(rejectedPaymentEntity);
    }

    @Override
    public boolean hasPendingRejectedPayment(Long paymentGroupId) {
        return rejectedPaymentRepository.existsByPaymentGroup_IdAndRejectStatus(paymentGroupId, RejectionStatus.PENDING);
    }

    @Override
    public boolean hasPendingRejectedPayment(List<Long> paymentIds) {
        return rejectedPaymentRepository.existsByPayment_idInAndRejectStatus(paymentIds, RejectionStatus.PENDING);
    }
}
