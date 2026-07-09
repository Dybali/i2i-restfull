CREATE SEQUENCE customer_seq START WITH 1 INCREMENT BY 1 NOCACHE NOCYCLE;

CREATE TABLE customers (
    id          NUMBER(19)       NOT NULL,
    first_name  VARCHAR2(100)    NOT NULL,
    last_name   VARCHAR2(100)    NOT NULL,
    email       VARCHAR2(255)    NOT NULL,
    phone       VARCHAR2(20),
    created_at  TIMESTAMP        DEFAULT CURRENT_TIMESTAMP NOT NULL,
    CONSTRAINT pk_customers PRIMARY KEY (id),
    CONSTRAINT uk_customers_email UNIQUE (email)
);
