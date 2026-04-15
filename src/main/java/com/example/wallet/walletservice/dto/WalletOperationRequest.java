package com.example.wallet.walletservice.dto;


import com.example.wallet.walletservice.model.OperationType;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class WalletOperationRequest {
    private UUID walletId;
    private OperationType operationType;
    private BigDecimal amount;
}