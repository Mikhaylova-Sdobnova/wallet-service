package com.example.wallet.walletservice.service;



import com.example.wallet.walletservice.model.OperationType;

import java.math.BigDecimal;
import java.util.UUID;

public interface WalletService {

    public void process(UUID walletId, OperationType type, BigDecimal amount);
    BigDecimal getBalance(UUID walletId);
}