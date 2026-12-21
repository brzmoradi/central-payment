insert into TB_SYSTEM_TYPES s (s.CODE,
                               s.SYSTEM_TYPE,
                               s.TITLE,
                               s.TITLE_EN,
                               s.CREATED_BY,
                               s.CREATED_DATE,
                               s.DESCRIPTION,
                               s.UPDATED_BY,
                               s.UPDATED_DATE)
values (10,
    'PENSION',
    'مستمری',
    'pension',
    'system',
    current_date,
    'توضیحات برای سیستم مستمری',
    'system',
    current_date);


insert into TB_SYSTEM_TYPES s (s.CODE,
                               s.SYSTEM_TYPE,
                               s.TITLE,
                               s.TITLE_EN,
                               s.CREATED_BY,
                               s.CREATED_DATE,
                               s.DESCRIPTION,
                               s.UPDATED_BY,
                               s.UPDATED_DATE)
values (20,
    'CUSTOMER_CLUB',
    'باشگاه مشتریان',
    'customer club',
    'system',
    current_date,
    'توضیحات برای سیستم باشگاه مشتریان',
    'system',
    current_date);


INSERT INTO TB_SUB_SYSTEM_TYPES su (su.SYSTEM_TYPE_ID,
                                    su.CODE,
                                    su.TITLE,
                                    su.TITLE_EN,
                                    su.CREATED_BY,
                                    su.CREATED_DATE,
                                    su.UPDATED_BY,
                                    su.UPDATED_DATE,
                                    su.DESCRIPTION)
select s.ID,
       '20',
       'زیرسیستم باشگاه مشتریان',
       'customer club sub type',
       'system',
       current_date,
       'system',
       current_date,
       'توضیحات زیر سیستم باشگاه مشتریان'
from TB_SYSTEM_TYPES s
where SYSTEM_TYPE = 'CUSTOMER_CLUB'

