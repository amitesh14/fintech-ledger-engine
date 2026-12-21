package fintech_ledger_engine.fintech_ledger.repository;
import fintech_ledger_engine.fintech_ledger.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long>{
    
    
}