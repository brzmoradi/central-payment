CREATE TABLE TB_PENSION_PAYMENT
(
    payment_id                          NUMBER(38, 0) NOT NULL,
    coworker                            NUMBER(1),
    pensioner_number                    VARCHAR2(12),
    edict_persian_date                  NUMBER(8 , 0),
    postpone_payment_persian_month_date NUMBER(6 , 0),

    pension_confirm_user                VARCHAR2(10),
    pension_confirm_date                TIMESTAMP(8),
    financial_confirm_user              VARCHAR2(10),
    financial_confirm_date              TIMESTAMP(8),
    branch_manager_confirm_user         VARCHAR2(10),
    branch_manager_confirm_date         TIMESTAMP(8),

    CONSTRAINT PK_TB_PENSION_PAYMENT_ID PRIMARY KEY (payment_id),
    constraint FK_TB_PENSION_PAYMENT__PAYMENT FOREIGN KEY (payment_id) REFERENCES TB_PAYMENT (id)
);


COMMENT
ON COLUMN TB_PENSION_PAYMENT.pensioner_number IS 'شماره مستمری';

COMMENT
ON COLUMN TB_PENSION_PAYMENT.coworker IS 'همکار/غیرهمکار';

COMMENT
ON COLUMN TB_PENSION_PAYMENT.postpone_payment_persian_month_date IS 'تاریخ ماه پرداخت معوقه';
