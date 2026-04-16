package com.example.wallet.walletservice.exception.response;

public record ErrorResponse(
        String message,
        int status,
        String timestamp
) {}