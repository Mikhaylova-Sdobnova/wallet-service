package com.example.wallet.walletservice.dto;

import java.math.BigDecimal;

public record WalletResponse(
        BigDecimal balance
) {}