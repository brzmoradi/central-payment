package ir.tamin.finance.payment.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TEMPORARY_BRANCH")
public record TemporaryBranchEntity(@Id Integer branchId) {
}
