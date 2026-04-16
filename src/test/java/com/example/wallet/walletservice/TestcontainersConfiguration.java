package com.example.wallet.walletservice;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

@TestConfiguration
public class TestcontainersConfiguration {

    @Bean
    static PostgreSQLContainer<?> postgresContainer() {

        PostgreSQLContainer<?> container =
                new PostgreSQLContainer<>("postgres:16");

        container.start();

        return container;
    }

    @DynamicPropertySource
    static void registerProps(DynamicPropertyRegistry registry,
                              PostgreSQLContainer<?> container) {

        registry.add("spring.datasource.url", container::getJdbcUrl);
        registry.add("spring.datasource.username", container::getUsername);
        registry.add("spring.datasource.password", container::getPassword);
    }
}
