package ir.tamin.finance.payment.service;

import java.util.List;

public interface TemporaryBranchService {
    void initiate(List<Integer> branchIds);

    long count();

    List<Integer> getAll();
}
