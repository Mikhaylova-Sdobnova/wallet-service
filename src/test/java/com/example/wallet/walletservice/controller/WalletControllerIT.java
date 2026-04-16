package com.example.wallet.walletservice.controller;

import com.example.wallet.walletservice.dto.WalletOperationRequest;
import com.example.wallet.walletservice.dto.WalletResponse;
import com.example.wallet.walletservice.exception.response.ErrorResponse;
import com.example.wallet.walletservice.model.OperationType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.context.annotation.Import;
import org.springframework.http.*;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.utility.TestcontainersConfiguration;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(TestcontainersConfiguration.class)
class WalletControllerIT {

    @Autowired
    private TestRestTemplate restTemplate;
    private static final UUID WALLET_ID =
            UUID.fromString("00000000-0000-0000-0000-000000000001");

    @BeforeEach
    void setup() {
        restTemplate.postForEntity(
                "/api/v1/wallet",
                new WalletOperationRequest(
                        WALLET_ID,
                        OperationType.DEPOSIT,
                        BigDecimal.valueOf(10000)
                ),
                Void.class
        );
    }

    @Test
    void getBalanceSuccess() {
        ResponseEntity<WalletResponse> response = restTemplate.getForEntity(
                "/api/v1/wallets/" + WALLET_ID,
                WalletResponse.class
        );
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    void depositSuccess() {
        ResponseEntity<Void> response = restTemplate.postForEntity(
                "/api/v1/wallet",
                new WalletOperationRequest(
                        WALLET_ID,
                        OperationType.DEPOSIT,
                        BigDecimal.valueOf(1000)
                ),
                Void.class
        );
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void withdrawSuccess() {
        ResponseEntity<Void> response = restTemplate.postForEntity(
                "/api/v1/wallet",
                new WalletOperationRequest(
                        WALLET_ID,
                        OperationType.WITHDRAW,
                        BigDecimal.valueOf(500)
                ),
                Void.class
        );
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void returnInsufficientFunds() {
        ResponseEntity<ErrorResponse> response = restTemplate.postForEntity(
                "/api/v1/wallet",
                new WalletOperationRequest(
                        WALLET_ID,
                        OperationType.WITHDRAW,
                        BigDecimal.valueOf(999999)
                ),
                ErrorResponse.class
        );
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        Assertions.assertNotNull(response.getBody());
        assertThat(response.getBody().message())
                .contains("Insufficient funds");
    }

    @Test
    void returnWalletNotFound() {
        ResponseEntity<ErrorResponse> response = restTemplate.postForEntity(
                "/api/v1/wallet",
                new WalletOperationRequest(
                        UUID.fromString("00000000-0000-0000-0000-000000000999"),
                        OperationType.WITHDRAW,
                        BigDecimal.TEN
                ),
                ErrorResponse.class
        );
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void returnBadRequestForInvalidJson() {
        String invalidJson = "{ \"walletId\": ";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> request = new HttpEntity<>(invalidJson, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(
                "/api/v1/wallet",
                request,
                String.class
        );
        assertThat(response.getStatusCode()).isIn(
                HttpStatus.BAD_REQUEST,
                HttpStatus.UNPROCESSABLE_ENTITY
        );
        assertThat(response.getBody()).containsIgnoringCase("invalid");
    }
}