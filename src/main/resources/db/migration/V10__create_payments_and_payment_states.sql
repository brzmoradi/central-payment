CREATE TABLE TB_PAYMENT
(
    id                           NUMBER(38, 0),
    created_by                   VARCHAR2(100),
    created_date                 TIMESTAMP(8) DEFAULT sysdate,
    updated_by                   VARCHAR2(100),
    updated_date                 TIMESTAMP(8) DEFAULT sysdate,
    last_status                  VARCHAR2(50),
    amount                       NUMBER(38, 0),
    first_name                   VARCHAR2(255),
    last_name                    VARCHAR2(255),
    branch_id                    NUMBER(5 ,0),
    insurance_number             VARCHAR2(20),
    nationality                  VARCHAR2(2),
    national_code                VARCHAR2(15),
    account_number               VARCHAR2(100),
    account_type                 VARCHAR2(50),
    reference_id                 VARCHAR2(100),
    reference_doc                VARCHAR2(255),
    reference_time               TIMESTAMP(8),
    calculate_start_persian_date NUMBER(8 , 0),
    calculate_end_persian_date   NUMBER(8 , 0),
    effective_persian_date       NUMBER(8 , 0),
    bank_id                      NUMBER(15, 0),
    system_id                    NUMBER(3,0),
    sub_system_id                NUMBER(5 ,0),
    alphabet_code                NUMBER(2,0),
    payment_source               NUMERIC(2),
    period_persian_month_date    NUMERIC(6),
    ACCOUNT_CODE                 VARCHAR2(10),
    CONSTRAINT UK_TB_PAYMENT_REFERENCE_SYSTEM UNIQUE (reference_id, system_id),
    CONSTRAINT FK_TB_PAYMENT_SYSTEM_TYPE_ID FOREIGN KEY (system_id) REFERENCES TB_SYSTEM_TYPES (id),
    CONSTRAINT FK_TB_PAYMENT_SUB_SYSTEM_TYPE_ID FOREIGN KEY (sub_system_id) REFERENCES TB_SUB_SYSTEM_TYPES (id),
    CONSTRAINT FK_TB_PAYMENT_BRANCH_ID FOREIGN KEY (branch_id) REFERENCES TB_BRANCHES (id),
    CONSTRAINT PK_TB_PAYMENT_ID PRIMARY KEY (id)
);

create sequence SQ_PAYMENT_IDENTIFIER start with 1000000 increment by 100 cache 10000 nocycle noorder;

CREATE TABLE TB_PAYMENT_STATES
(
    id           NUMBER(38,0) GENERATED ALWAYS AS IDENTITY (START WITH 1 INCREMENT BY 1 CACHE 100000),
    payment_id   NUMBER(38, 0),
    created_by   VARCHAR2(100),
    created_date TIMESTAMP(8) default sysdate,
    status       VARCHAR2(50),
    description  NVARCHAR2(255),
    CONSTRAINT PK_TB_PAYMENT_STATES_ID PRIMARY KEY (id),
    constraint FK_TB_PAYMENT_STATES_PAYMENT_ID foreign key (payment_id) references TB_PAYMENT (id)
);