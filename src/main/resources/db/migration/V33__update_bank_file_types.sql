update TB_BANK bt
set bt.BANK_FILE_HANDLE_TYPE='REFAH',
    bt.TITLE_EN='refah'
where CODE = '01';

update TB_BANK bt
set bt.BANK_FILE_HANDLE_TYPE='MELLI',
    bt.TITLE_EN='melli'
where CODE = '02';

update TB_BANK bt
set bt.BANK_FILE_HANDLE_TYPE='MELLAT',
    bt.TITLE_EN='mellat'
where CODE = '03';


update TB_BANK bt
set bt.BANK_FILE_HANDLE_TYPE='TEJARAT',
    bt.TITLE_EN='tejarat'
where CODE = '04';


update TB_BANK bt
set bt.BANK_FILE_HANDLE_TYPE='SADERAT',
    bt.TITLE_EN='saderat'
where CODE = '05';


update TB_BANK bt
set bt.BANK_FILE_HANDLE_TYPE='KESHAVARZI',
    bt.TITLE_EN='keshavarzi'
where CODE = '06';


update TB_BANK bt
set bt.BANK_FILE_HANDLE_TYPE='SEPAH',
    bt.TITLE_EN='sepah'
where CODE = '07';


