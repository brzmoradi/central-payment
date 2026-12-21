CREATE TABLE TB_CUSTOMER_CLUB_PAYMENT
(
    payment_id           NUMERIC(38) NOT NULL,
    loan_number          VARCHAR2(25),
    installment_number   VARCHAR2(25),
    application_type     numeric(3),
    store_name           varchar2(100),
    store_id             varchar2(50),
    invoice_persian_date NUMERIC(8),
    invoice_id           VARCHAR2(50),
    invoice_date         TIMESTAMP(8),
    CONSTRAINT PK_TB_CUSTOMER_CLUB_PAYMENT_ID PRIMARY KEY (payment_id),
    constraint FK_TB_CUSTOMER_CLUB_PAYMENT__PAYMENT FOREIGN KEY (payment_id) REFERENCES TB_PAYMENT (id)
);
