create or replace synonym TB_BRANCH
    for BASEINFO.TB_BRANCH;

create or replace synonym TB_CITY
    for BASEINFO.TB_CITY;

create or replace synonym TB_PROVINCE
    for BASEINFO.TB_PROVINCE;

create or replace view VW_BRANCHE as
select T3.Provincecode,
       T3.Provincename,
       T2.Citycode,
       T2.Cityname,
       T1.Brhcode,
       T1.Brhname,
       T1.brhkind,
       T1.status,
       case
           when t1.brhkind = '0' then 'ستاد مرکزي'
           when t1.brhkind = '1' then 'شعب'
           when t1.brhkind = '2' then 'اداره کل'
           when t1.brhkind = '3' then 'طب کار'
           when t1.brhkind = '4' then 'مديريت درمان'
           when t1.brhkind = '5' then 'کارگذاري'
           when t1.brhkind = '8' then 'اسناد پزشکي'
           else 'ساير' end                 as brhkindname,
       nvl((select S1.Brhname
            from baseinfo.tb_branch S1
                     join baseinfo.tb_city S2 on S2.CITYCODE = S1.Citycode
            where S2.Provincecode = T2.Provincecode
              and ((T1.Brhkind in ('3', '4') and S1.Brhkind = '4') or (T1.Brhkind = '1' and S1.Brhkind = '2'))
              and rownum = 1), t1.brhname) as ManagementName,
       nvl((select S1.BRHCODE
            from baseinfo.tb_branch S1
                     join baseinfo.tb_city S2 on S2.CITYCODE = S1.Citycode
            where S2.Provincecode = T2.Provincecode
              and ((T1.Brhkind in ('3', '4') and S1.Brhkind = '4') or (T1.Brhkind = '1' and S1.Brhkind = '2'))
              and rownum = 1), t1.brhcode) as ManagementCode
from baseinfo.tb_branch T1
         join baseinfo.tb_city T2 on T2.CITYCODE = T1.Citycode
         join baseinfo.tb_province T3 on T3.Provincecode = T2.Provincecode