package ir.tamin.finance.payment.enums;

import lombok.Getter;

@Getter
public enum BranchType {
    HEAD_QUARTERS("0", "ستاد مرکزي"),
    BRANCHES("1", "شعب"),
    GENERAL_DIRECTORATE("2", "اداره کل"),
    OCCUPATIONAL_MEDICINE("3", "طب کار"),
    TREATMENT_MANAGEMENT("4", "مديريت درمان"),
    PLACEMENT("5", "کارگذاري"),
    MEDICAL_DOCUMENTS("8", "اسناد پزشکي"),
    OTHERS("9", "سایر");

    BranchType(String code, String persianName) {
        this.code = code;
        this.persianName = persianName;
    }

    private final String code;
    private final String persianName;

    public static BranchType fromCode(String code) {
        for (BranchType branchType : values()) {
            if (branchType.code.equals(code))
                return branchType;
        }

        return OTHERS;
    }

    public static BranchType fromName(String persianName) {
        for (BranchType branchType : values()) {
            if (branchType.persianName.equals(persianName))
                return branchType;
        }

        return OTHERS;
    }
}
