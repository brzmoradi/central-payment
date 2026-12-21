package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.repository.TemporaryBranchRepository;
import ir.tamin.finance.payment.service.TemporaryBranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TemporaryBranchServiceImpl implements TemporaryBranchService {

    private final TemporaryBranchRepository temporaryBranchRepository;

    @Override
    public void initiate(List<Integer> branchIds) {
        if (CollectionUtils.isEmpty(branchIds)) {
            throw new BadRequestException("branch.selected.ids.must.not.be.empty");
        }
        temporaryBranchRepository.initiate(branchIds);
    }

    @Override
    public long count() {
        return temporaryBranchRepository.count();
    }

    @Override
    public List<Integer> getAll() {
        return temporaryBranchRepository.getAll();
    }

}