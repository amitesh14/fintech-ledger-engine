package fintech_ledger_engine.fintech_ledger.entity;

import java.time.Instant;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import jakarta.persistence.PrePersist;

import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "transactions",uniqueConstraints = @UniqueConstraint(columnNames = {"idempotency_key"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;
    @Column(name="idempotency_key",length=100)
    private String idempotencyKey;
    private String description;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length=20)
    private TransactionStatus status;
    @Column(name= "created_at",nullable = false,updatable = false)
    private Instant createdAt;
    @PrePersist
    protected void onCreate(){
        if(this.createdAt==null)
            this.createdAt=Instant.now();
    }
}
