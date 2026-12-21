package ir.tamin.finance.payment.mapper.report;

import ir.tamin.finance.payment.dto.report.csv.PensionPaymentGroupDetailDTO;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.service.CoWorkerService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class PensionPaymentGroupDetailReportMapper implements AbstractReportMapper<PensionPaymentEntity, PensionPaymentGroupDetailDTO> {
    @Autowired
    private CoWorkerService coWorkerService;

    @Named("coworker")
    protected String coWorker(boolean coWorker) {
        return coWorkerService.coWorker(coWorker);
    }

    @Mapping(target = "coworker", source = "coworker", qualifiedByName = "coworker")
    public abstract PensionPaymentGroupDetailDTO map(PensionPaymentEntity entity);
}
