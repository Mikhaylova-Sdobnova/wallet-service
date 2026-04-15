package com.example.wallet.walletservice.repository;

import com.example.wallet.walletservice.entity.Wallet;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.UUID;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, UUID> {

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
          AND w.balance >= :amount
    """)
    int withdraw(@Param("id") UUID id,
                 @Param("amount") BigDecimal amount);
}