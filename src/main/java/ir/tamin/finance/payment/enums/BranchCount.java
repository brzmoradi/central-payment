package ir.tamin.finance.payment.enums;

import ir.tamin.finance.payment.exception.BranchCountNotSupportedException;
import lombok.Getter;

@Getter
public enum BranchCount {
    LESS_THAN_2000("کمتر از 2000"),
    GREATER_THAN_2000("بیشتر از 2000");

    private final String persianName;

    BranchCount(String persianName) {
        this.persianName = persianName;
    }

    public static BranchCount fromName(String persianName) {
        for (BranchCount branchCount : values()) {
            if (branchCount.persianName.equals(persianName))
                return branchCount;
        }

        throw new BranchCountNotSupportedException();
    }
}
