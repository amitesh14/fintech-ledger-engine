package fintech_ledger_engine.fintech_ledger.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

import fintech_ledger_engine.fintech_ledger.entity.LedgerEntry;

public interface LedgerEntryRepository extends JpaRepository<LedgerEntry,Long>{
    List<LedgerEntry> findByWalletIdOrderByCreatedAtDesc(Long walletId);
    List<LedgerEntry> findByTransactionId(UUID transactionId);
}
