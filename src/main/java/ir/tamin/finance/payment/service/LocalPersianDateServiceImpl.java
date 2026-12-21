package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.date.LocalPersianDateDTO;
import ir.tamin.finance.payment.util.PersianDateUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class LocalPersianDateServiceImpl implements LocalPersianDateService {

    @Override
    public LocalPersianDateDTO currentPersianDate() {
        return PersianDateUtils.convertToLocalPersianDate(LocalDate.now());
    }
}
