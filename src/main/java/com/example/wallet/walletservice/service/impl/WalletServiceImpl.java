package com.example.wallet.walletservice.service.impl;

import com.example.wallet.walletservice.model.OperationType;
import com.example.wallet.walletservice.repository.WalletRepository;
import com.example.wallet.walletservice.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;

    @Override
    @Transactional
    public void process(UUID walletId, OperationType type, BigDecimal amount) {

        int updated;

        switch (type) {
            case DEPOSIT -> updated = walletRepository.deposit(walletId, amount);
            case WITHDRAW -> updated = walletRepository.withdraw(walletId, amount);
            default -> throw new IllegalArgumentException("Unknown operation");
        }

        if (updated == 0) {
            throw new RuntimeException("Wallet not found or insufficient funds");
        }
    }

    @Override
    public BigDecimal getBalance(UUID walletId) {
        return walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"))
                .getBalance();
    }
}