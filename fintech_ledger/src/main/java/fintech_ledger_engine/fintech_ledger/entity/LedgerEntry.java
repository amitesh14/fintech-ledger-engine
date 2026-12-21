package fintech_ledger_engine.fintech_ledger.entity;
import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ledger_entries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LedgerEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name ="transaction_id",nullable = false)
    private Transaction transaction;
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name="wallet_id",nullable = false)
    private Wallet wallet;
    @Enumerated(EnumType.STRING)
    @Column(name="entry_type",nullable = false, length=10)
    private EntryType entryType;
    @Column(precision = 19,scale = 4,nullable = false)
    private BigDecimal amount;
    @Column(name="created_at",nullable = false,updatable = false)
    private Instant createdAt;
    @PrePersist
    protected void onCreate(){
        if(createdAt==null)
            createdAt=Instant.now();
    }

}
