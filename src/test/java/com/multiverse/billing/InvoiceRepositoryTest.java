package com.multiverse.billing;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * A real Spring Boot test against the PostgreSQL container running on this VM.
 * Read-only, so it is safe to run over and over.
 */
@SpringBootTest
class InvoiceRepositoryTest {

    @Autowired
    private InvoiceRepository repository;

    @Test
    void seedDataIsPresent() {
        assertThat(repository.count()).isEqualTo(2);
    }

    @Test
    void findsPaidInvoices() {
        assertThat(repository.findByStatus("PAID")).hasSize(1);
    }
}
