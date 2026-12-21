CREATE GLOBAL TEMPORARY TABLE TB_TEMPORARY_PENSION_PAYMENT_REPORT
(
    id                                  NUMBER(38),
    payment_id                          Number(38),
    first_name                          VARCHAR2(255),
    last_name                           VARCHAR2(255),
    national_code                       VARCHAR2(15),
    nationality                         VARCHAR2(100),
    alphabet_code                       NUMBER(2,0),
    alphabet_letter                     VARCHAR2(1),
    amount                              Number(38),
    last_status                         varchar2(80),
    sub_system_code                     VARCHAR2(8),
    sub_system_title                    NVARCHAR2(100),
    coworker                            VARCHAR2(20),
    pensioner_number                    VARCHAR2(12),
    bank_title                          NVARCHAR2(100),
    bank_code                           VARCHAR2(50),
    branch_title                        NVARCHAR2(100),
    branch_code                         VARCHAR2(10),
    city_name                           NVARCHAR2(100),
    city_code                           VARCHAR2(10),
    province_name                       VARCHAR2(100),
    province_code                       VARCHAR2(10),
    calculate_start_persian_date        VARCHAR2(10),
    calculate_end_persian_date          VARCHAR2(10),
    pension_confirm_user                VARCHAR2(10),
    pension_confirm_persian_date        varchar2(15),
    financial_confirm_user              VARCHAR2(10),
    financial_confirm_persian_date      varchar2(15),
    branch_manager_confirm_user         VARCHAR2(10),
    branch_manager_confirm_persian_date varchar2(15)

) ON COMMIT DELETE ROWS;

CREATE INDEX IDX_TB_TEMPORARY_PENSION_PAYMENT_REPORT_ID
    ON TB_TEMPORARY_PENSION_PAYMENT_REPORT (payment_id);