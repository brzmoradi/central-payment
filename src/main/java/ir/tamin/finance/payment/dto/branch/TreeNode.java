package ir.tamin.finance.payment.dto.branch;

import java.util.List;

public record TreeNode(String label, String value, List<TreeNode> children) {}