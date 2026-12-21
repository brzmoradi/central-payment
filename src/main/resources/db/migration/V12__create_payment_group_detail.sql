CREATE TABLE TB_PAYMENT_GROUP_DETAIL
(
    id               NUMBER(38, 0) GENERATED ALWAYS AS IDENTITY (START WITH 1 INCREMENT BY 1 CACHE 100000),
    payment_id       NUMBER(38, 0) NOT NULL,
    payment_group_id NUMBER(38, 0) NOT NULL,
    deposit_account_number varchar2(30),
    created_by       VARCHAR2(30),
    created_date     TIMESTAMP(8) DEFAULT sysdate,
    constraint FK__PAYMENT_DETAIL_GROUP_PAYMENT_ID FOREIGN KEY (payment_id) REFERENCES TB_PAYMENT (id),
    constraint FK__PAYMENT_DETAIL_GROUP_PAYMENT_GROUP_ID FOREIGN KEY (payment_group_id) REFERENCES TB_PAYMENT_GROUP (id),
    constraint UK__PAYMENT_DETAIL_ID primary key (id)
);
