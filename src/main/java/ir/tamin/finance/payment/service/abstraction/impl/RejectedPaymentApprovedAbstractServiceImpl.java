package ir.tamin.finance.payment.service.abstraction.impl;

import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupCalculateUpdateCmd;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCountRejectTypeDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentQueryWithPaymentGroupDTO;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadCreationCommand;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.RejectionStatus;
import ir.tamin.finance.payment.enums.ReturnType;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.repository.RejectedPaymentQueryDslRepository;
import ir.tamin.finance.payment.repository.RejectedPaymentRepository;
import ir.tamin.finance.payment.repository.ReturnPaymentDetailQueryDslRepository;
import ir.tamin.finance.payment.service.PaymentGroupCalculatorService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.RejectedPaymentService;
import ir.tamin.finance.payment.service.RemovePaymentService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.RejectedPaymentApprovedAbstractService;
import ir.tamin.finance.payment.service.processor.RejectedPaymentServiceProcessor;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentHeadService;
import ir.tamin.springframework.security.tokencontext.TokenContext;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
public abstract class RejectedPaymentApprovedAbstractServiceImpl implements RejectedPaymentApprovedAbstractService {

    private final RejectedPaymentQueryDslRepository repository;
    private final SystemTypeService systemTypeService;
    private final PaymentGroupService paymentGroupService;
    private final RemovePaymentService removePaymentService;
    private final RejectedPaymentServiceProcessor rejectedPaymentServiceProcessor;
    private final PaymentGroupCalculatorService paymentGroupCalculatorService;
    private final TokenContext tokenContext;
    private final RejectedPaymentRepository rejectedPaymentRepository;
    private final ReturnPaymentHeadService returnPaymentHeadService;
    private final ReturnPaymentDetailQueryDslRepository returnPaymentDetailQueryDslRepository;

    @Transactional
    @Override
    public void approveInternalSystems(Long paymentGroupId) {
        PaymentGroupResult paymentGroupResult = getPaymentGroup(paymentGroupId);
        Boolean statusBeforeChequeIssued = paymentGroupService.isStatusBeforeChequeIssued(paymentGroupId);
        var selectedRejectedIds = approve(paymentGroupId, RejectType.INTERNAL_SYSTEM, statusBeforeChequeIssued);
        ReturnPaymentHeadResult returnPaymentHeadResult = returnPaymentHeadService.create(ReturnPaymentHeadCreationCommand.builder()
                .paymentGroupId(paymentGroupId)
                .systemTypeId(paymentGroupResult.getSystem().id())
                .returnType(ReturnType.REJECT)
                .countDetail(repository.getCount(selectedRejectedIds))
                .build());
        int count = returnPaymentDetailQueryDslRepository.insertReturnPaymentDetailRejected(
                returnPaymentHeadResult.getId(),
                paymentGroupResult.getSystem().id(),
                paymentGroupResult.getId(),
                RejectionStatus.PENDING,
                RejectType.INTERNAL_SYSTEM);
        long countOfRejectedPaymentChanged = repository.setStatus(selectedRejectedIds, RejectionStatus.APPROVED, tokenContext.getCurrentUser().getName(), paymentGroupResult.getLastStatusEnum().getReturnStage());

        if (statusBeforeChequeIssued) {
            var paymentGroupCalculatorResult = paymentGroupCalculatorService.calculatePaymentGroup(paymentGroupId);
            PaymentGroupCalculateUpdateCmd paymentGroupCalculateUpdateCmd = new PaymentGroupCalculateUpdateCmd();
            paymentGroupCalculateUpdateCmd.setCount(paymentGroupCalculatorResult.count());
            paymentGroupCalculateUpdateCmd.setSumAmount(paymentGroupCalculatorResult.sumAmount());
            paymentGroupService.updatePaymentGroupCalculation(paymentGroupId, paymentGroupCalculateUpdateCmd);
        }

    }

    @Transactional
    @Override
    public void     approveBankRejected(Long paymentGroupId) {
        PaymentGroupResult paymentGroupResult = getPaymentGroup(paymentGroupId);
        Boolean statusBeforeChequeIssued = paymentGroupService.isStatusBeforeChequeIssued(paymentGroupId);
        var selectedRejectedIds = approve(paymentGroupId, RejectType.BANK, statusBeforeChequeIssued);
        ReturnPaymentHeadResult returnPaymentHeadResult = returnPaymentHeadService.create(ReturnPaymentHeadCreationCommand.builder()
                .paymentGroupId(paymentGroupId)
                .systemTypeId(paymentGroupResult.getSystem().id())
                .returnType(ReturnType.REJECT)
                .countDetail(repository.getCount(selectedRejectedIds))
                .build());
        int count = returnPaymentDetailQueryDslRepository.insertReturnPaymentDetailRejected(
                returnPaymentHeadResult.getId(),
                paymentGroupResult.getSystem().id(),
                paymentGroupResult.getId(),
                RejectionStatus.PENDING,
                RejectType.BANK);

        long countOfRejectedPaymentChanged = repository.setStatus(selectedRejectedIds,
                RejectionStatus.APPROVED,
                tokenContext.getCurrentUser().getName(),
                paymentGroupResult.getLastStatusEnum().getReturnStage());

        if (statusBeforeChequeIssued) {
            var paymentGroupCalculatorResult = paymentGroupCalculatorService.calculatePaymentGroup(paymentGroupId);
            PaymentGroupCalculateUpdateCmd paymentGroupCalculateUpdateCmd = new PaymentGroupCalculateUpdateCmd();
            paymentGroupCalculateUpdateCmd.setCount(paymentGroupCalculatorResult.count());
            paymentGroupCalculateUpdateCmd.setSumAmount(paymentGroupCalculatorResult.sumAmount());
            paymentGroupService.updatePaymentGroupCalculation(paymentGroupId, paymentGroupCalculateUpdateCmd);
        }
    }

    @Transactional
    @Override
    public void approveOriginSystems(Long paymentGroupId) {
        PaymentGroupResult paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);
        Boolean statusBeforeChequeIssued = paymentGroupService.isStatusBeforeChequeIssued(paymentGroupId);
        var selectedRejectedIds = approve(paymentGroupId, RejectType.ORIGIN_SYSTEM, statusBeforeChequeIssued);
        ReturnPaymentHeadResult returnPaymentHeadResult = returnPaymentHeadService.create(ReturnPaymentHeadCreationCommand.builder()
                .paymentGroupId(paymentGroupId)
                .systemTypeId(paymentGroupResult.getSystem().id())
                .returnType(ReturnType.REJECT)
                .countDetail(repository.getCount(selectedRejectedIds))
                .build());
        int count = returnPaymentDetailQueryDslRepository.insertReturnPaymentDetailRejected(
                returnPaymentHeadResult.getId(),
                paymentGroupResult.getSystem().id(),
                paymentGroupResult.getId(),
                RejectionStatus.PENDING,
                RejectType.ORIGIN_SYSTEM);

        long countOfRejectedPaymentChanged = repository.setStatus(selectedRejectedIds, RejectionStatus.APPROVED, tokenContext.getCurrentUser().getName(), paymentGroupResult.getLastStatusEnum().getReturnStage());

        if (statusBeforeChequeIssued) {
            var paymentGroupCalculatorResult = paymentGroupCalculatorService.calculatePaymentGroup(paymentGroupId);
            PaymentGroupCalculateUpdateCmd paymentGroupCalculateUpdateCmd = new PaymentGroupCalculateUpdateCmd();
            paymentGroupCalculateUpdateCmd.setCount(paymentGroupCalculatorResult.count());
            paymentGroupCalculateUpdateCmd.setSumAmount(paymentGroupCalculatorResult.sumAmount());
            paymentGroupService.updatePaymentGroupCalculation(paymentGroupId, paymentGroupCalculateUpdateCmd);
        }

    }

    @Transactional
    @Override
    public void approveInternalSystems(Long paymentGroupId, List<Long> rejectedPaymentIds) {
        PaymentGroupResult paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);

        var approvedRejectedPayments = approve(paymentGroupResult, rejectedPaymentIds, RejectType.INTERNAL_SYSTEM);

        var returnPaymentHeadResult = returnPaymentHeadService.create(ReturnPaymentHeadCreationCommand.builder()
                .paymentGroupId(paymentGroupId)
                .paymentGroupId(paymentGroupResult.getId())
                .systemTypeId(paymentGroupResult.getSystem().id())
                .returnType(ReturnType.REJECT)
                .countDetail((long) rejectedPaymentIds.size())
                .build());
        returnPaymentDetailQueryDslRepository.insertReturnPaymentDetailRejected(returnPaymentHeadResult.getId(),
                paymentGroupResult.getSystem().id(),
                paymentGroupResult.getId(),
                approvedRejectedPayments.stream().map(RejectedPaymentQueryWithPaymentGroupDTO::getRejectedPaymentId).toList());
    }

    @Transactional
    @Override
    public void approveBankRejected(Long paymentGroupId, List<Long> rejectedPaymentIds) {
        PaymentGroupResult paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);
        var approvedRejectedPayments = approve(paymentGroupResult, rejectedPaymentIds, RejectType.BANK);
        var returnPaymentHeadResult = returnPaymentHeadService.create(ReturnPaymentHeadCreationCommand.builder()
                .paymentGroupId(paymentGroupId)
                .paymentGroupId(paymentGroupResult.getId())
                .systemTypeId(paymentGroupResult.getSystem().id())
                .returnType(ReturnType.REJECT)
                .countDetail((long) rejectedPaymentIds.size())
                .build());
        returnPaymentDetailQueryDslRepository.insertReturnPaymentDetailRejected(returnPaymentHeadResult.getId(),
                paymentGroupResult.getSystem().id(),
                paymentGroupResult.getId(),
                approvedRejectedPayments.stream().map(RejectedPaymentQueryWithPaymentGroupDTO::getRejectedPaymentId).toList());
    }

    @Transactional
    @Override
    public void approveOriginSystems(Long paymentGroupId, List<Long> rejectedPaymentIds) {
        PaymentGroupResult paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);

        var selectedPaymentIds = approve(paymentGroupResult, rejectedPaymentIds, RejectType.ORIGIN_SYSTEM);

        var returnPaymentHeadResult = returnPaymentHeadService.create(ReturnPaymentHeadCreationCommand.builder()
                .paymentGroupId(paymentGroupId)
                .paymentGroupId(paymentGroupResult.getId())
                .systemTypeId(paymentGroupResult.getSystem().id())
                .returnType(ReturnType.REJECT)
                .countDetail((long) rejectedPaymentIds.size())
                .build());
        returnPaymentDetailQueryDslRepository.insertReturnPaymentDetailRejected(returnPaymentHeadResult.getId(),
                paymentGroupResult.getSystem().id(),
                paymentGroupResult.getId(),
                selectedPaymentIds.stream().map(RejectedPaymentQueryWithPaymentGroupDTO::getRejectedPaymentId).toList());
    }

    private JPAQuery<Long> approve(Long paymentGroupId, RejectType rejectType, Boolean statusBeforeChequeIssued) {
        var countWithPaymentGroup = countOfPendingRejectedPayments(paymentGroupId, rejectType);
        var predicate = repository.getPredicate(paymentGroupId, getSystemTypeResult().id(), rejectType, RejectionStatus.PENDING);
        JPAQuery<Long> selectedPaymentIds = repository.getSelectedPaymentIds(predicate);
        long countOfChanged = removePaymentService.removePaymentFromPaymentGroup(selectedPaymentIds, paymentGroupId, rejectType.getPaymentStatus(), statusBeforeChequeIssued);
        return repository.getSelectedIds(predicate);
    }


    private List<RejectedPaymentQueryWithPaymentGroupDTO> approve(PaymentGroupResult paymentGroupResult, List<Long> rejectedPaymentIds, RejectType rejectType) {

        if (CollectionUtils.isEmpty(rejectedPaymentIds) || rejectedPaymentIds.size() > 100) {
            throw new BadRequestException("rejected.payment.selected.ids.not.valid");
        }

        var rejectedPaymentQueryWithPaymentGroupDTOs = repository.getWithPaymentGroupIdAndRejectedPaymentId(paymentGroupResult.getId(),
                rejectedPaymentIds,
                getSystemTypeResult().id(),
                rejectType,
                RejectionStatus.PENDING);

        if (rejectedPaymentIds.size() != rejectedPaymentQueryWithPaymentGroupDTOs.size()) {
            throw new BadRequestException("rejected.payment.selected.status.not.valid");
        }
        Boolean statusBeforeChequeIssued = paymentGroupService.isStatusBeforeChequeIssued(paymentGroupResult.getId());
        for (RejectedPaymentQueryWithPaymentGroupDTO item : rejectedPaymentQueryWithPaymentGroupDTOs) {
            removePaymentService.removePaymentFromPaymentGroup(item.getPaymentId(),
                    paymentGroupResult.getId(),
                    rejectType.getPaymentStatus(),
                    statusBeforeChequeIssued);
            getRejectedPaymentService()
                    .setStatus(item.getRejectedPaymentId(), RejectionStatus.APPROVED, paymentGroupResult.getLastStatusEnum().getReturnStage());
        }
        if (statusBeforeChequeIssued) {
            var paymentGroupCalculatorResult = paymentGroupCalculatorService.calculatePaymentGroup(paymentGroupResult.getId());
            PaymentGroupCalculateUpdateCmd paymentGroupCalculateUpdateCmd = new PaymentGroupCalculateUpdateCmd();
            paymentGroupCalculateUpdateCmd.setCount(paymentGroupCalculatorResult.count());
            paymentGroupCalculateUpdateCmd.setSumAmount(paymentGroupCalculatorResult.sumAmount());
            paymentGroupService.updatePaymentGroupCalculation(paymentGroupResult.getId(), paymentGroupCalculateUpdateCmd);
        }
        return rejectedPaymentQueryWithPaymentGroupDTOs;
    }

    @Override
    public RejectedPaymentCountRejectTypeDTO countOfPendingRejectedPayments(Long paymentGroupId, RejectType rejectType) {
        var countWithPaymentGroup = repository.getCountWithPaymentGroup(paymentGroupId,
                getSystemTypeResult().id(),
                rejectType,
                RejectionStatus.PENDING);

        if (countWithPaymentGroup == null || countWithPaymentGroup.getCount() == 0) {
            throw new BadRequestException("rejected.payment.not.exist.for.this.group");
        }

        return countWithPaymentGroup;
    }

    @Transactional
    @Override
    public void remove(Long paymentGroupId, List<Long> rejectedPaymentIds) {
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());
        var paymentGroupResult = paymentGroupService.getById(paymentGroupId);

        if (!systemTypeResult.systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }

        if (CollectionUtils.isEmpty(rejectedPaymentIds)) {
            throw new BadRequestException("rejected.payment.ids.not.be.empty");
        }

        if (rejectedPaymentIds.size() > 10) {
            throw new BadRequestException("rejected.payment.ids.selected.is.bigger.than.10");
        }

        long countInPending = rejectedPaymentRepository.countByIdInAndSystemType_IdAndRejectStatusAndPaymentGroup_Id(rejectedPaymentIds, systemTypeResult.id(), RejectionStatus.PENDING, paymentGroupResult.getId());
        if (countInPending != rejectedPaymentIds.size()) {
            throw new BadRequestException("rejected.payment.not.in.pending.status");
        }
        var currentUser = tokenContext.getCurrentUser();
        int updatedCount = rejectedPaymentRepository.updateRejectStatusByIdsAndGroup(rejectedPaymentIds, paymentGroupResult.getId(), RejectionStatus.REJECTED, currentUser.getUsername(), null, LocalDateTime.now());
        if (updatedCount != rejectedPaymentIds.size()) {
            throw new BadRequestException("rejected.payment.not.updated");
        }
    }


    private PaymentGroupResult getPaymentGroup(Long paymentGroupId) {
        var paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);
        if (!paymentGroupResult.getSystem().systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }
        if (paymentGroupResult.getLastStatusEnum().equals(PaymentGroupStatus.CHEQUE_ISSUE)) {
            throw new BadRequestException("payment.group.status.cheque.issue.not.approved");
        }
        return paymentGroupResult;
    }


    public SystemTypeResult getSystemTypeResult() {
        return systemTypeService.getSystemTypeByType(getSystemType());
    }


    public abstract SystemTypeEnum getSystemType();


    public RejectedPaymentService<?> getRejectedPaymentService() {
        return rejectedPaymentServiceProcessor.getService(getSystemType());
    }
}
