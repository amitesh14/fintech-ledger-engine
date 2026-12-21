package fintech_ledger_engine.fintech_ledger.repository;

import java.util.Optional;
import java.util.UUID;
import fintech_ledger_engine.fintech_ledger.entity.Transaction;

import org.springframework.data.jpa.repository.JpaRepository;



public interface TransactionRepository extends JpaRepository<Transaction,UUID>{
    Optional<Transaction> findByIdempotencyKey(String idempotencyKey);
    
}
