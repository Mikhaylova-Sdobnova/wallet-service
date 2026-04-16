package com.example.wallet.walletservice.service.impl;

import com.example.wallet.walletservice.entity.Wallet;
import com.example.wallet.walletservice.exception.InsufficientFundsException;
import com.example.wallet.walletservice.exception.WalletNotFoundException;
import com.example.wallet.walletservice.exception.WalletOperationException;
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

        switch (type) {

            case DEPOSIT -> handleDeposit(walletId, amount);

            case WITHDRAW -> handleWithdraw(walletId, amount);

            default -> throw new WalletOperationException(
                    "Unknown operation type: " + type
            );
        }
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getBalance(UUID walletId) {

        return walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException(
                        "Wallet not found: " + walletId
                ))
                .getBalance();
    }

    private void handleDeposit(UUID walletId, BigDecimal amount) {

        Wallet wallet = walletRepository.findByIdForUpdate(walletId)
                .orElseThrow(() -> new WalletNotFoundException(
                        "Wallet not found: " + walletId
                ));

        wallet.setBalance(wallet.getBalance().add(amount));
    }

    private void handleWithdraw(UUID walletId, BigDecimal amount) {

        Wallet wallet = walletRepository.findByIdForUpdate(walletId)
                .orElseThrow(() -> new WalletNotFoundException(
                        "Wallet not found: " + walletId
                ));

        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException(wallet.getBalance());
        }

        wallet.setBalance(wallet.getBalance().subtract(amount));
    }
}