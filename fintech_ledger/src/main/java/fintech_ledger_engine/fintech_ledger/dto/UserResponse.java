package fintech_ledger_engine.fintech_ledger.dto;

//import java.math.BigDecimal;
import java.time.Instant;


public record UserResponse(Long id,String fullName,String email,String role, Instant createdAt) {

}
