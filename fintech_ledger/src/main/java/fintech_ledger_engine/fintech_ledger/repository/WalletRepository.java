package fintech_ledger_engine.fintech_ledger.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import fintech_ledger_engine.fintech_ledger.entity.Wallet;
import java.util.List;
import java.util.Optional;


public interface WalletRepository extends JpaRepository<Wallet,Long>{
   
    Optional<Wallet> findByUserIdAndCurrency(Long userId, String currency);
    List<Wallet> findByUserId(Long userId);


}
