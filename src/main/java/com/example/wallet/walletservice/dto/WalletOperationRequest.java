package com.example.wallet.walletservice.dto;


import com.example.wallet.walletservice.model.OperationType;

import java.math.BigDecimal;
import java.util.UUID;

public record WalletOperationRequest(
        UUID walletId,
        OperationType operationType,
        BigDecimal amount
) {}