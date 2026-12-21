package ir.tamin.finance.payment.dto.file;

import ir.tamin.finance.payment.enums.FileStatusEnum;

public interface FileContentProjection {

    Long getGroupId();

    Long getFileSizeBytes();

    FileStatusEnum getStatus();

    byte[] getContent();
}
