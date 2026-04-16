package com.example.wallet.walletservice.exception;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class InsufficientFundsException extends RuntimeException {

    private final BigDecimal currentBalance;

    public InsufficientFundsException(BigDecimal currentBalance) {
        super("Insufficient funds");
        this.currentBalance = currentBalance;
    }

}