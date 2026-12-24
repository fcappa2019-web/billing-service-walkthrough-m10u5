CREATE TABLE IF NOT EXISTS invoices (
    id           BIGSERIAL PRIMARY KEY,
    customer_ref VARCHAR(64)    NOT NULL,
    amount       NUMERIC(12, 2) NOT NULL,
    status       VARCHAR(32)    NOT NULL
);

INSERT INTO invoices (customer_ref, amount, status)
VALUES ('ACME-001', 120.00, 'PAID'),
       ('GLOBEX-002', 340.50, 'DUE');
