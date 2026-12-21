package fintech_ledger_engine.fintech_ledger.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    @Column(name="full_name", length = 100, nullable = false)
    
    private String fullName;
    @Column(unique = true,length = 150,nullable = false)
    private String email;
    @Column(name="password_hash", nullable = false)
    private String passwordHash;
    @Column(nullable = false, length = 20)
    private String role="ROLE_USER";
    @Column(name= "created_at",nullable = false,updatable = false)
    private Instant createdAt;
    @PrePersist
    protected void onCreate(){
        if(this.createdAt==null)
            this.createdAt=Instant.now();
    }
    
}
