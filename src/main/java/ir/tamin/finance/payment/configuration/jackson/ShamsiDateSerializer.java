package ir.tamin.finance.payment.configuration.jackson;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import ir.tamin.finance.payment.util.DateUtils;
import ir.tamin.finance.payment.util.PersianDateUtils;

import java.io.IOException;
import java.time.LocalDateTime;

public class ShamsiDateSerializer extends JsonSerializer<LocalDateTime> {

    @Override
    public void serialize(LocalDateTime value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        if (value == null) {
            gen.writeNull();
            return;
        }
        Integer shamsiDate = PersianDateUtils.convertToShamsi(value);
        String shamsiDateStr = PersianDateUtils.convertToFormattedDate(shamsiDate.longValue());

        gen.writeString(shamsiDateStr);
    }
}
