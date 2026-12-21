package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.dto.file.CreateFileStorageResult;

import java.io.InputStream;
import java.util.List;

public interface FileStorageAbstractService {

    CreateFileStorageResult get(Long id);

    void deleteById(Long id);

    List<CreateFileStorageResult> getControlFilesByPaymentGroupId(Long paymentGroupId);

    List<CreateFileStorageResult> getPaymentFilesByPaymentGroupId(Long paymentGroupId);

    InputStream getFileStream(Long id);

}
