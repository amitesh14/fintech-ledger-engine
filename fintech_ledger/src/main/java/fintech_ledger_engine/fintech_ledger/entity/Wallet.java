package fintech_ledger_engine.fintech_ledger.entity;
import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "wallets",uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "currency"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Wallet {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name= "user_id",nullable = false)
    private User user;
    @Column(precision = 19,scale = 4,nullable = false)
    private BigDecimal  balance=BigDecimal.ZERO;
    @Column(nullable = false, length = 3)
    private String currency="INR";
    @Column(name= "created_at",nullable = false,updatable = false)
    private Instant createdAt;
    @Column(name= "updated_at",nullable = false)
    private Instant updatedAt;
    @PrePersist
    protected void onCreate(){
        Instant now=Instant.now();

        if(this.createdAt==null){
            this.createdAt=now;
        }
            this.updatedAt=now;
    }
    @PreUpdate
     protected void onUpdate(){
            this.updatedAt=Instant.now();
    }
}
