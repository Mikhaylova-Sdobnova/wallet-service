package com.example.wallet.walletservice.repository;

import com.example.wallet.walletservice.entity.Wallet;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, UUID> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT w FROM Wallet w WHERE w.id = :id")
    Optional<Wallet> findByIdForUpdate(@Param("id") UUID id);

    @Modifying
    @Query("""
        UPDATE Wallet w
        SET w.balance = w.balance + :amount,
            w.updatedAt = CURRENT_TIMESTAMP
        WHERE w.id = :id
    """)
    int deposit(@Param("id") UUID id,
                @Param("amount") BigDecimal amount);

    @Modifying
    @Query("""
        UPDATE Wallet w
        SET w.balance = w.balance - :amount,
            w.updatedAt = CURRENT_TIMESTAMP
        WHERE w.id = :id
    """)
    int withdraw(@Param("id") UUID id,
                 @Param("amount") BigDecimal amount);
}