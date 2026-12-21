CREATE TABLE TB_AGGREGATE_ACCOUNT_SETTING_AUD (
    REV NUMBER(10) NOT NULL,
    REVTYPE NUMBER(3) NOT NULL,
    id NUMBER(10) NOT NULL,
    is_active NUMBER(1),
    aggregate_type VARCHAR2(50),
    account_number VARCHAR2(30),
    title VARCHAR2(100),
    description VARCHAR2(255),
    payment_source NUMBER(2),
    national_identity_number VARCHAR2(40),

    PRIMARY KEY (REV, ID)
);