package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.configuration.props.PagedProperties;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;


@Mapper(componentModel = "spring")
public abstract class PagedRestMapper {

    @Autowired
    protected PagedProperties properties;

    @Mapping(target = "pageRequest", source = ".")
    public abstract PagedCommand toCommand(PagedRequest getAllRequest);

    public PageRequest applyPagination(PagedRequest pageRequest) {
        int start = applyStart(pageRequest.start());
        int limit = applyLimit(pageRequest.limit());

        return PageRequest.of(start / limit, limit);
    }

    public int applyLimit(Integer limit) {
        if (limit == null) {
            return properties.getDefaultLimit();
        }
        return Math.min(limit, properties.getMaxLimit());
    }

    public int applyStart(Integer start) {
        if (start == null) {
            return 0;
        }
        return Math.max(start, 0);
    }
}
