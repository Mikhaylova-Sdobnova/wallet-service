package com.example.wallet.walletservice.controller;

import com.example.wallet.walletservice.dto.WalletOperationRequest;
import com.example.wallet.walletservice.dto.WalletResponse;
import com.example.wallet.walletservice.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @PostMapping("/wallet")
    public ResponseEntity<Void> process(@RequestBody WalletOperationRequest request) {

        walletService.process(
                request.getWalletId(),
                request.getOperationType(),
                request.getAmount()
        );

        return ResponseEntity.ok().build();
    }

    @GetMapping("/wallets/{id}")
    public ResponseEntity<WalletResponse> getBalance(@PathVariable UUID id) {

        BigDecimal balance = walletService.getBalance(id);

        return ResponseEntity.ok(new WalletResponse(balance));
    }
}