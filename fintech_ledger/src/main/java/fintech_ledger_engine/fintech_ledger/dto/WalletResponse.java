package fintech_ledger_engine.fintech_ledger.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record WalletResponse(Long id, Long userId, String currency, BigDecimal balance, Instant createdAt, Instant updatedAt) {

}
