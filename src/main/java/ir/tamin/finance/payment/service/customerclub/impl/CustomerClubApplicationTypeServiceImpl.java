package ir.tamin.finance.payment.service.customerclub.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.customerclub.applicationtype.CustomerClubApplicationTypeResult;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.repository.customerclub.CustomerClubApplicationTypeRepository;
import ir.tamin.finance.payment.service.customerclub.CustomerClubApplicationTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerClubApplicationTypeServiceImpl implements CustomerClubApplicationTypeService {

    private final CustomerClubApplicationTypeRepository customerClubApplicationTypeRepository;

    @Override
    public CustomerClubApplicationTypeResult getCustomerClubApplicationType(Integer applicationTypeCode) {
        var customerClubApplicationTypeEntity = customerClubApplicationTypeRepository.findByCode(applicationTypeCode)
                .orElseThrow(() -> new NotFoundException("customer.club.application.type.code.not.found"));
        return new CustomerClubApplicationTypeResult(customerClubApplicationTypeEntity.getCode(), customerClubApplicationTypeEntity.getTitle()
        );
    }

    @Override
    public PagedResult<CustomerClubApplicationTypeResult> getCustomerClubApplicationType() {
        var result = customerClubApplicationTypeRepository.findAll()
                .stream()
                .map(item -> new CustomerClubApplicationTypeResult(item.getCode(), item.getTitle()))
                .toList();
        return PagedResult.<CustomerClubApplicationTypeResult>builder()
                .list(result)
                .total(result.size())
                .build();
    }
}
