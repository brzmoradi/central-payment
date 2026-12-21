package ir.tamin.finance.payment.service.file;

import ir.tamin.finance.payment.dto.strategy.BankFileStrategyKey;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@Slf4j
public class BankFileStrategyFactory {

    private final Map<BankFileStrategyKey, BankFileStreamGenerator> strategyMap = new HashMap<>();

    @Autowired
    public BankFileStrategyFactory(Map<String, BankFileStreamGenerator> writers) {
        for (BankFileStreamGenerator writer : writers.values()) {
                BankFileStrategyKey key = new BankFileStrategyKey(writer.getBank(), writer.getFileType());
                if (strategyMap.containsKey(key)) {
                    throw new IllegalStateException(String.format("Duplicate writer for Bank=%s, Type=%s", key.bankFileType(), key.exportFileStrategy()));
                }
                strategyMap.put(key, writer);
                log.debug("✓ Registered: {}", key);
        }
    }

    @SuppressWarnings("unchecked")
    public BankFileStreamGenerator getStrategy(BankFileHandleType bank, FileTypeEnum type) {
        return Optional.ofNullable(strategyMap.get(new BankFileStrategyKey(bank, type)))
                .orElseThrow(() -> new BadRequestException(
                        String.format("Writer not found for Bank=%s, Type=%s", bank, type)));
    }

    public List<FileTypeEnum> getSupportedTypes(BankFileHandleType bank) {
        return strategyMap.keySet().stream()
                .filter(key -> key.bankFileType().equals(bank))
                .map(BankFileStrategyKey::exportFileStrategy)
                .collect(Collectors.toList());
    }

}
