package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.date.LocalPersianDateDTO;
import ir.tamin.finance.payment.rest.dto.date.LocalPersianDateResponse;

public class PersianDateMapper {

    public static LocalPersianDateResponse map(LocalPersianDateDTO localPersianDateDTO) {
        return new LocalPersianDateResponse(
                String.valueOf(localPersianDateDTO.year()),
                String.format("%02d", localPersianDateDTO.month()),
                String.format("%02d", localPersianDateDTO.day())
        );
    }

}
