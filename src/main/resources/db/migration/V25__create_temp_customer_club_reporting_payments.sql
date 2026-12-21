CREATE GLOBAL TEMPORARY TABLE TB_TEMPORARY_CUSTOMER_CLUB_PAYMENT_REPORT
(
    id                   NUMBER(38),
    payment_id           Number(38),
    first_name           VARCHAR2(255),
    last_name            VARCHAR2(255),
    national_code        VARCHAR2(15),
    nationality          VARCHAR2(100),
    alphabet_code        NUMBER(2),
    alphabet_letter      VARCHAR2(1),
    amount               Number(38),
    last_status          varchar2(80),
    sub_system_code      VARCHAR2(8),
    sub_system_title     VARCHAR2(100),
    branch_title         VARCHAR2(100),
    application_type     VARCHAR2(100),
    store_name           VARCHAR2(100),
    store_id             VARCHAR2(100),
    loan_number          VARCHAR2(25),
    installment_number   VARCHAR2(25),
    invoice_persian_date VARCHAR2(12),
    invoice_id           VARCHAR2(50)

) ON COMMIT DELETE ROWS;

CREATE INDEX IDX_TB_TEMPORARY_CUSTOMER_CLUB_PAYMENT_REPORT
    ON TB_TEMPORARY_CUSTOMER_CLUB_PAYMENT_REPORT (payment_id);