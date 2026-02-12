CREATE
EXTENSION IF NOT EXISTS pg_trgm;

-- setting unique index when deleted is true
ALTER TABLE permissions DROP CONSTRAINT IF EXISTS permission_code_deleted_uindex;
ALTER TABLE roles DROP CONSTRAINT IF EXISTS role_code_deleted_uindex;
ALTER TABLE auth_users DROP CONSTRAINT IF EXISTS auth_user_username_deleted_uindex;
ALTER TABLE attachments DROP CONSTRAINT IF EXISTS attachment_path_file_deleted_unique_index;

CREATE UNIQUE INDEX permission_code_deleted_uindex ON permissions (code, deleted) WHERE deleted = FALSE;
CREATE UNIQUE INDEX role_code_deleted_uindex ON roles (code, deleted) WHERE deleted = FALSE;
CREATE UNIQUE INDEX auth_user_username_deleted_uindex ON auth_users (username, deleted) WHERE deleted = FALSE;
CREATE UNIQUE INDEX attachment_path_file_deleted_unique_index ON attachments (path_file, deleted) WHERE deleted = FALSE;

-- 1. Username bo'yicha tezkor qidiruv
CREATE INDEX idx_user_username_active
    ON auth_users (username) WHERE deleted = FALSE;

-- 2. Full name bo‘yicha qidiruv (searchKey uchun) - ILIKE uchun GIN
CREATE INDEX idx_user_fullname_active_gin
    ON auth_users USING gin (full_name gin_trgm_ops)
    WHERE deleted = FALSE;

-- 3. Username bo‘yicha ham ILIKE qidiruv bor (searchKey uchun)
CREATE INDEX idx_user_username_active_gin
    ON auth_users USING gin (username gin_trgm_ops)
    WHERE deleted = FALSE;

-- Auto filling of regions and districts of Uzbekistan
INSERT INTO regions("id", "created_at", "created_by", "deleted", "name_uz", "name_ru", "name_en")
VALUES (1726, now(), 0, false, 'Toshkent shahri', 'Город Ташкент', 'Tashkent city'),
       (1703, now(), 0, false, 'Andijon viloyati', 'Андижанская область', 'Andijan region'),
       (1730, now(), 0, false, 'Farg‘ona viloyati', 'Ферганская область', 'Fergana region'),
       (1712, now(), 0, false, 'Navoiy viloyati', 'Навоийская область', 'Navoi region'),
       (1735, now(), 0, false, 'Qoraqalpog‘iston Respublikasi', 'Республика Каракалпакстан',
        'Republic of Karakalpakstan'),
       (1724, now(), 0, false, 'Sirdaryo viloyati', 'Сырдарьинская область', 'Sirdarya region'),
       (1733, now(), 0, false, 'Xorazm viloyati', 'Хорезмская область', 'Khorezm region'),
       (1727, now(), 0, false, 'Toshkent viloyati', 'Ташкентская область', 'Tashkent region'),
       (1722, now(), 0, false, 'Surxondaryo viloyati', 'Сурхандарьинская область', 'Surkhandarya region'),
       (1710, now(), 0, false, 'Qashqadaryo viloyati', 'Кашкадарьинская область', 'Kashkadarya region'),
       (1718, now(), 0, false, 'Samarqand viloyati', 'Самаркандская область', 'Samarkand region'),
       (1714, now(), 0, false, 'Namangan viloyati', 'Наманганская область', 'Namangan region'),
       (1708, now(), 0, false, 'Jizzax viloyati', 'Джизакская область', 'Jizzakh region'),
       (1706, now(), 0, false, 'Buxoro viloyati', 'Бухарская область', 'Bukhara region');


INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_ru", "name_en", "region_id")
VALUES (1703002, now(), 0, false, 'Qorasuv shahri', 'Город Карасу', 'Qorasuv city', 1703),
       (1703202, now(), 0, false, 'Oltinko''l tumani', 'Олтинкульский район', 'Oltinko‘l district', 1703),
       (1703203, now(), 0, false, 'Andijon tumani', 'Андижанский район', 'Andijan district', 1703),
       (1703206, now(), 0, false, 'Baliqchi tumani', 'Балыкчинский район', 'Baliqchi district', 1703),
       (1703209, now(), 0, false, 'Bo''ston tumani', 'Бустонский район', 'Bo‘ston district', 1703),
       (1703210, now(), 0, false, 'Buloqboshi tumani', 'Булакбашинский район', 'Buloqboshi district', 1703),
       (1703211, now(), 0, false, 'Jalaquduq tumani', 'Джалакудукский район', 'Jalaquduq district', 1703),
       (1703214, now(), 0, false, 'Izboskan tumani', 'Избасканский район', 'Izboskan district', 1703),
       (1703217, now(), 0, false, 'Ulug''nor tumani', 'Улугнорский район', 'Ulug‘nor district', 1703),
       (1703220, now(), 0, false, 'Qo''rg''ontepa tumani', 'Кургантепинский район', 'Qo‘rg‘ontepa district', 1703),
       (1703224, now(), 0, false, 'Asaka tumani', 'Асакинский район', 'Asaka district', 1703),
       (1703227, now(), 0, false, 'Marxamat tumani', 'Мархаматский район', 'Marhamat district', 1703),
       (1703230, now(), 0, false, 'Shaxrixon tumani', 'Шахрихонский район', 'Shahrixon district', 1703),
       (1703232, now(), 0, false, 'Paxtaobod tumani', 'Пахтаабадский район', 'Paxtaobod district', 1703),
       (1703236, now(), 0, false, 'Xo''jaobod tumani', 'Ходжаабадский район', 'Xo‘jaobod district', 1703),
       (1703401, now(), 0, false, 'Andijon shahri', 'Город Андижан', 'Andijan city', 1703),
       (1703408, now(), 0, false, 'Xonobod shahri', 'Город Ханабад', 'Xonobod city', 1703);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_en", "name_ru", "region_id")
VALUES (1706204, now(), 0, false, 'Olot tumani', 'Olot district', 'Олотский район', 1706),
       (1706207, now(), 0, false, 'Buxoro tumani', 'Bukhara district', 'Бухарский район', 1706),
       (1706212, now(), 0, false, 'Vobkent tumani', 'Vabkent district', 'Вабкентский район', 1706),
       (1706215, now(), 0, false, 'G‘ijduvon tumani', 'Gijduvon district', 'Гиждуванский район', 1706),
       (1706219, now(), 0, false, 'Kogon tumani', 'Kogon district', 'Каганский район', 1706),
       (1706230, now(), 0, false, 'Qorako‘l tumani', 'Karakul district', 'Каракульский район', 1706),
       (1706232, now(), 0, false, 'Qorovulbozor tumani', 'Korovulbazar district', 'Караулбазарский район', 1706),
       (1706240, now(), 0, false, 'Peshku tumani', 'Peshku district', 'Пешкунский район', 1706),
       (1706242, now(), 0, false, 'Romitan tumani', 'Romitan district', 'Ромитанский район', 1706),
       (1706246, now(), 0, false, 'Jondor tumani', 'Jondor district', 'Жондорский район', 1706),
       (1706258, now(), 0, false, 'Shofirkon tumani', 'Shofirkon district', 'Шафирканский район', 1706),
       (1706401, now(), 0, false, 'Buxoro shahri', 'Bukhara city', 'Город Бухара', 1706),
       (1706403, now(), 0, false, 'Kogon shahri', 'Kogon city', 'Город Каган', 1706);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_en", "name_ru", "region_id")
VALUES (1708201, now(), 0, false, 'Arnasoy tumani', 'Arnasay district', 'Арнасайский район', 1708),
       (1708204, now(), 0, false, 'Baxmal tumani', 'Bakhmal district', 'Бахмальский район', 1708),
       (1708209, now(), 0, false, 'G‘allaorol tumani', 'Gallaorol district', 'Галляаральский район', 1708),
       (1708212, now(), 0, false, 'Sharof Rashidov tumani', 'Sharof Rashidov district', 'Шараф Рашидовский район',
        1708),
       (1708215, now(), 0, false, 'Do‘stlik tumani', 'Dustlik district', 'Дустликский район', 1708),
       (1708218, now(), 0, false, 'Zomin tumani', 'Zomin district', 'Зоминский район', 1708),
       (1708220, now(), 0, false, 'Zarbdor tumani', 'Zarbdor district', 'Зарбдарский район', 1708),
       (1708223, now(), 0, false, 'Mirzacho‘l tumani', 'Mirzachul district', 'Мирзачульский район', 1708),
       (1708225, now(), 0, false, 'Zafarobod tumani', 'Zafarobod district', 'Зафарабадский район', 1708),
       (1708228, now(), 0, false, 'Paxtakor tumani', 'Paxtakor district', 'Пахтакорский район', 1708),
       (1708235, now(), 0, false, 'Forish tumani', 'Forish district', 'Фаришский район', 1708),
       (1708237, now(), 0, false, 'Yangiobod tumani', 'Yangiabad district', 'Янгиабадский район', 1708),
       (1708401, now(), 0, false, 'Jizzax shahri', 'Jizzakh city', 'Город Джизак', 1708);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_en", "name_ru", "region_id")
VALUES (1710207, now(), 0, false, 'G‘uzor tumani', 'Guzar district', 'Гузарский район', 1710),
       (1710212, now(), 0, false, 'Dehqonobod tumani', 'Dehqonobod district', 'Дехканабадский район', 1710),
       (1710220, now(), 0, false, 'Qamashi tumani', 'Qamashi district', 'Камашинский район', 1710),
       (1710224, now(), 0, false, 'Qarshi tumani', 'Qarshi district', 'Каршинский район', 1710),
       (1710229, now(), 0, false, 'Koson tumani', 'Koson district', 'Касанский район', 1710),
       (1710232, now(), 0, false, 'Kitob tumani', 'Kitab district', 'Китабский район', 1710),
       (1710233, now(), 0, false, 'Mirishkor tumani', 'Mirishkor district', 'Миришкорский район', 1710),
       (1710234, now(), 0, false, 'Muborak tumani', 'Muborak district', 'Муборакский район', 1710),
       (1710235, now(), 0, false, 'Nishon tumani', 'Nishon district', 'Нишанский район', 1710),
       (1710237, now(), 0, false, 'Kasbi tumani', 'Kasbi district', 'Касбийский район', 1710),
       (1710240, now(), 0, false, 'Ko‘kdala tumani', 'Kukdala district', 'Кукдалинский район', 1710),
       (1710242, now(), 0, false, 'Chiroqchi tumani', 'Chiroqchi district', 'Чиракчинский район', 1710),
       (1710243, now(), 0, false, 'Kukdala tumani', 'Kukdala district', 'Кукдалинский район', 1710),
       (1710245, now(), 0, false, 'Shahrisabz tumani', 'Shahrisabz district', 'Шахрисабзский район', 1710),
       (1710250, now(), 0, false, 'Yakkabog‘ tumani', 'Yakkabog district', 'Яккабагский район', 1710),
       (1710401, now(), 0, false, 'Qarshi shahri', 'Qarshi city', 'Город Карши', 1710),
       (1710405, now(), 0, false, 'Shahrisabz shahri', 'Shahrisabz city', 'Город Шахрисабз', 1710);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_en", "name_ru", "region_id")
VALUES (1712211, now(), 0, false, 'Konimex tumani', 'Konimex district', 'Канимехский район', 1712),
       (1712216, now(), 0, false, 'Qiziltepa tumani', 'Kiziltepa district', 'Кызылтепинский район', 1712),
       (1712230, now(), 0, false, 'Navbahor tumani', 'Navbahor district', 'Навбахорский район', 1712),
       (1712234, now(), 0, false, 'Karmana tumani', 'Karmana district', 'Карманинский район', 1712),
       (1712238, now(), 0, false, 'Nurota tumani', 'Nurota district', 'Нуратаский район', 1712),
       (1712244, now(), 0, false, 'Tomdi tumani', 'Tomdi district', 'Тамдынский район', 1712),
       (1712248, now(), 0, false, 'Uchquduq tumani', 'Uchquduq district', 'Учкудукский район', 1712),
       (1712251, now(), 0, false, 'Xatirchi tumani', 'Khatirchi district', 'Хатырчинский район', 1712),
       (1712401, now(), 0, false, 'Navoiy shahri', 'Navoi city', 'Город Навои', 1712),
       (1712408, now(), 0, false, 'Zarafshon shahri', 'Zarafshan city', 'Город Зарафшан', 1712),
       (1712412, now(), 0, false, 'G‘ozg‘on shahri', 'Gazgan city', 'Город Газган', 1712);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_en", "name_ru", "region_id")
VALUES (1714204, now(), 0, false, 'Mingbuloq tumani', 'Mingbuloq district', 'Мингбулокский район', 1714),
       (1714207, now(), 0, false, 'Kosonsoy tumani', 'Kosonsoy district', 'Касансайский район', 1714),
       (1714212, now(), 0, false, 'Namangan tumani', 'Namangan district', 'Наманганский район', 1714),
       (1714216, now(), 0, false, 'Norin tumani', 'Norin district', 'Нарынский район', 1714),
       (1714219, now(), 0, false, 'Pop tumani', 'Pop district', 'Папский район', 1714),
       (1714224, now(), 0, false, 'To‘raqo‘rg‘on tumani', 'Turaqorgon district', 'Туракурганский район', 1714),
       (1714229, now(), 0, false, 'Uychi tumani', 'Uychi district', 'Уйчинский район', 1714),
       (1714234, now(), 0, false, 'Uchqo‘rg‘on tumani', 'Uchqorgon district', 'Учкурганский район', 1714),
       (1714236, now(), 0, false, 'Chortoq tumani', 'Chortoq district', 'Чартакский район', 1714),
       (1714237, now(), 0, false, 'Chust tumani', 'Chust district', 'Чустский район', 1714),
       (1714242, now(), 0, false, 'Yangiqo‘rg‘on tumani', 'Yangiqorgon district', 'Янгикурганский район', 1714),
       (1714401, now(), 0, false, 'Namangan shahri', 'Namangan city', 'Город Наманган', 1714),
       (1714402, now(), 0, false, 'Davlatobod tumani', 'Davlatobod district', 'Давлатабадский район', 1714),
       (1714403, now(), 0, false, 'Yangi Namangan tumani', 'Yangi Namangan district', 'Янги Наманганский район', 1714);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_en", "name_ru", "region_id")
VALUES (1718203, now(), 0, false, 'Oqdaryo tumani', 'Oqdaryo district', 'Акдарьинский район', 1718),
       (1718206, now(), 0, false, 'Bulung‘ur tumani', 'Bulungur district', 'Булунгурский район', 1718),
       (1718209, now(), 0, false, 'Jomboy tumani', 'Jomboy district', 'Джамбайский район', 1718),
       (1718212, now(), 0, false, 'Ishtixon tumani', 'Ishtikhon district', 'Иштыханский район', 1718),
       (1718215, now(), 0, false, 'Kattaqo‘rg‘on tumani', 'Kattakorgon district', 'Каттакурганский район', 1718),
       (1718216, now(), 0, false, 'Qo‘shrabot tumani', 'Qoshrabot district', 'Кушработский район', 1718),
       (1718218, now(), 0, false, 'Narpay tumani', 'Narpay district', 'Нарпайский район', 1718),
       (1718224, now(), 0, false, 'Payariq tumani', 'Payariq district', 'Пайарыкский район', 1718),
       (1718227, now(), 0, false, 'Pastdarg‘om tumani', 'Pastdargom district', 'Пастдаргомский район', 1718),
       (1718230, now(), 0, false, 'Paxtachi tumani', 'Paxtachi district', 'Пахтачинский район', 1718),
       (1718233, now(), 0, false, 'Samarqand tumani', 'Samarkand district', 'Самаркандский район', 1718),
       (1718235, now(), 0, false, 'Nurobod tumani', 'Nurobod district', 'Нурабадский район', 1718),
       (1718236, now(), 0, false, 'Urgut tumani', 'Urgut district', 'Ургутский район', 1718),
       (1718238, now(), 0, false, 'Tayloq tumani', 'Tayloq district', 'Тайлакский район', 1718),
       (1718401, now(), 0, false, 'Samarqand shahri', 'Samarkand city', 'Город Самарканд', 1718),
       (1718406, now(), 0, false, 'Kattaqo‘rg‘on shahri', 'Kattakorgon city', 'Город Каттакурган', 1718);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_en", "name_ru", "region_id")
VALUES (1722201, now(), 0, false, 'Oltinsoy tumani', 'Oltinsoy district', 'Алтынсайский район', 1722),
       (1722202, now(), 0, false, 'Angor tumani', 'Angor district', 'Ангорский район', 1722),
       (1722203, now(), 0, false, 'Bandixon tumani', 'Bandikhon district', 'Бандихонский район', 1722),
       (1722204, now(), 0, false, 'Boysun tumani', 'Boysun district', 'Байсунский район', 1722),
       (1722207, now(), 0, false, 'Muzrabot tumani', 'Muzrabot district', 'Музработский район', 1722),
       (1722210, now(), 0, false, 'Denov tumani', 'Denov district', 'Денауский район', 1722),
       (1722212, now(), 0, false, 'Jarqo‘rg‘on tumani', 'Jarkurgan district', 'Джаркурганский район', 1722),
       (1722214, now(), 0, false, 'Qumqo‘rg‘on tumani', 'Qumkurgan district', 'Кумкурганский район', 1722),
       (1722215, now(), 0, false, 'Qiziriq tumani', 'Qiziriq district', 'Кызырыкский район', 1722),
       (1722217, now(), 0, false, 'Sariosiyo tumani', 'Sariosiyo district', 'Сариасийский район', 1722),
       (1722220, now(), 0, false, 'Termiz tumani', 'Termez district', 'Термезский район', 1722),
       (1722221, now(), 0, false, 'Uzun tumani', 'Uzun district', 'Узунский район', 1722),
       (1722223, now(), 0, false, 'Sherobod tumani', 'Sherobod district', 'Шерабадский район', 1722),
       (1722226, now(), 0, false, 'Sho‘rchi tumani', 'Shurchi district', 'Шурчинский район', 1722),
       (1722401, now(), 0, false, 'Termiz shahri', 'Termez city', 'Город Термез', 1722);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_en", "name_ru", "region_id")
VALUES (1724206, now(), 0, false, 'Oqoltin tumani', 'Oqoltin district', 'Акалтынский район', 1724),
       (1724212, now(), 0, false, 'Boyovut tumani', 'Boyovut district', 'Баяутский район', 1724),
       (1724216, now(), 0, false, 'Sayxunobod tumani', 'Saykhunabad district', 'Сайхунободский район', 1724),
       (1724220, now(), 0, false, 'Guliston tumani', 'Guliston district', 'Гулистанский район', 1724),
       (1724226, now(), 0, false, 'Sardoba tumani', 'Sardoba district', 'Сардобинский район', 1724),
       (1724228, now(), 0, false, 'Mirzaobod tumani', 'Mirzaabad district', 'Мирзаабадский район', 1724),
       (1724231, now(), 0, false, 'Sirdaryo tumani', 'Sirdaryo district', 'Сырдарьинский район', 1724),
       (1724235, now(), 0, false, 'Xovos tumani', 'Khovos district', 'Хавасский район', 1724),
       (1724401, now(), 0, false, 'Guliston shahri', 'Guliston city', 'Город Гулистан', 1724),
       (1724410, now(), 0, false, 'Shirin shahri', 'Shirin city', 'Город Ширин', 1724),
       (1724413, now(), 0, false, 'Yangiyer shahri', 'Yangiyer city', 'Город Янгиер', 1724),
       (1724414, now(), 0, false, 'Baxt shahri', 'Baxt city', 'Город Бахт', 1724);
INSERT INTO districts("id", "created_at", "created_by", "deleted",
                     "name_uz", "name_en", "name_ru", "region_id")
VALUES (1726262, now(), 0, false, 'Uchtepa tumani', 'Uchtepa district', 'Учтепинский район', 1726),
       (1726264, now(), 0, false, 'Bektemir tumani', 'Bektemir district', 'Бектемирский район', 1726),
       (1726266, now(), 0, false, 'Yunusobod tumani', 'Yunusabad district', 'Юнусабадский район', 1726),
       (1726269, now(), 0, false, 'Mirzo Ulugʻbek tumani', 'Mirzo Ulugbek district', 'Мирзо-Улугбекский район', 1726),
       (1726273, now(), 0, false, 'Mirobod tumani', 'Mirobod district', 'Мирабадский район', 1726),
       (1726277, now(), 0, false, 'Shayxontohur tumani', 'Shaykhantakhur district', 'Шайхонтахурский район', 1726),
       (1726280, now(), 0, false, 'Olmazor tumani', 'Olmazor district', 'Алмазарский район', 1726),
       (1726283, now(), 0, false, 'Sirgʻali tumani', 'Sirgali district', 'Сергелийский район', 1726),
       (1726287, now(), 0, false, 'Yakkasaroy tumani', 'Yakkasaray district', 'Яккасарайский район', 1726),
       (1726290, now(), 0, false, 'Yashnobod tumani', 'Yashnabad district', 'Яшнабадский район', 1726),
       (1726292, now(), 0, false, 'Yangihayot tumani', 'Yangihayot district', 'Янгиҳаётский район', 1726),
       (1726294, now(), 0, false, 'Chilonzor tumani', 'Chilanzar district', 'Чиланзарский район', 1726);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_ru", "name_en", "region_id")
VALUES (1727206, now(), 0, false, 'Oqqo‘rg‘on tumani', 'Оккурганский район', 'Oqqorgon district', 1727),
       (1727212, now(), 0, false, 'Ohangaron tumani', 'Ахангаранский район', 'Ohangaron district', 1727),
       (1727220, now(), 0, false, 'Bekobod tumani', 'Бекабадский район', 'Bekobod district', 1727),
       (1727224, now(), 0, false, 'Bo‘stonliq tumani', 'Бостанлыкский район', 'Bustonliq district', 1727),
       (1727228, now(), 0, false, 'Bo‘ka tumani', 'Букинский район', 'Buka district', 1727),
       (1727233, now(), 0, false, 'Quyichirchiq tumani', 'Куйичирчикский район', 'Quyichirchiq district', 1727),
       (1727237, now(), 0, false, 'Zangiota tumani', 'Зангиатинский район', 'Zangiota district', 1727),
       (1727239, now(), 0, false, 'Yuqorichirchiq tumani', 'Юкоричирчикский район', 'Yuqorichirchiq district', 1727),
       (1727248, now(), 0, false, 'Qibray tumani', 'Кибрайский район', 'Qibray district', 1727),
       (1727249, now(), 0, false, 'Parkent tumani', 'Паркентский район', 'Parkent district', 1727),
       (1727250, now(), 0, false, 'Piskent tumani', 'Пискентский район', 'Piskent district', 1727),
       (1727253, now(), 0, false, 'O‘rtachirchiq tumani', 'Уртачирчикский район', 'Ortachirchiq district', 1727),
       (1727256, now(), 0, false, 'Chinoz tumani', 'Чиназский район', 'Chinoz district', 1727),
       (1727259, now(), 0, false, 'Yangiyo‘l tumani', 'Янгиёльский район', 'Yangiyol district', 1727),
       (1727265, now(), 0, false, 'Toshkent tumani', 'Ташкентский район', 'Tashkent district', 1727),
       (1727401, now(), 0, false, 'Nurafshon shahri', 'Нурафшан город', 'Nurafshon city', 1727),
       (1727404, now(), 0, false, 'Olmaliq shahri', 'Алмалык город', 'Olmaliq city', 1727),
       (1727407, now(), 0, false, 'Angren shahri', 'Ангрен город', 'Angren city', 1727),
       (1727413, now(), 0, false, 'Bekobod shahri', 'Бекабад город', 'Bekobod city', 1727),
       (1727415, now(), 0, false, 'Ohangaron shahri', 'Ахангаран город', 'Ohangaron city', 1727),
       (1727419, now(), 0, false, 'Chirchiq shahri', 'Чирчик город', 'Chirchiq city', 1727),
       (1727424, now(), 0, false, 'Yangiyo‘l shahri', 'Янгиёль город', 'Yangiyol city', 1727);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_ru", "name_en", "region_id")
VALUES (1730203, now(), 0, false, 'Oltiariq tumani', 'Алтыарыкский район', 'Oltiariq district', 1730),
       (1730206, now(), 0, false, 'Qo‘shtepa tumani', 'Куштепинский район', 'Qoshtepa district', 1730),
       (1730209, now(), 0, false, 'Bog‘dod tumani', 'Багдадский район', 'Bogdod district', 1730),
       (1730212, now(), 0, false, 'Buvayda tumani', 'Бувайдинский район', 'Buvayda district', 1730),
       (1730215, now(), 0, false, 'Beshariq tumani', 'Бешарыкский район', 'Beshariq district', 1730),
       (1730218, now(), 0, false, 'Quva tumani', 'Кувинский район', 'Quva district', 1730),
       (1730221, now(), 0, false, 'Uchko‘prik tumani', 'Учкуприкский район', 'Uchkuprik district', 1730),
       (1730224, now(), 0, false, 'Rishton tumani', 'Риштанский район', 'Rishton district', 1730),
       (1730226, now(), 0, false, 'So‘x tumani', 'Сохский район', 'Sokh district', 1730),
       (1730227, now(), 0, false, 'Toshloq tumani', 'Ташлакский район', 'Tashloq district', 1730),
       (1730230, now(), 0, false, 'O‘zbekiston tumani', 'Узбекистанский район', 'Uzbekistan district', 1730),
       (1730233, now(), 0, false, 'Farg‘ona tumani', 'Ферганский район', 'Fergana district', 1730),
       (1730236, now(), 0, false, 'Dang‘ara tumani', 'Дангараский район', 'Dangara district', 1730),
       (1730238, now(), 0, false, 'Furqat tumani', 'Фуркатский район', 'Furqat district', 1730),
       (1730242, now(), 0, false, 'Yozyovon tumani', 'Язъяванский район', 'Yozyovon district', 1730),
       (1730401, now(), 0, false, 'Farg‘ona shahri', 'Фергана город', 'Fergana city', 1730),
       (1730405, now(), 0, false, 'Qo‘qon shahri', 'Коканд город', 'Kokand city', 1730),
       (1730408, now(), 0, false, 'Quvasoy shahri', 'Кувасай город', 'Quvasoy city', 1730),
       (1730412, now(), 0, false, 'Marg‘ilon shahri', 'Маргилан город', 'Margilan city', 1730);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_ru", "name_en", "region_id")
VALUES (1733204, now(), 0, false, 'Bog‘ot tumani', 'Боготский район', 'Bogot district', 1733),
       (1733208, now(), 0, false, 'Gurlan tumani', 'Гурленский район', 'Gurlan district', 1733),
       (1733212, now(), 0, false, 'Qo‘shko‘pir tumani', 'Кушкупырский район', 'Qoshkopir district', 1733),
       (1733217, now(), 0, false, 'Urganch tumani', 'Ургенчский район', 'Urgench district', 1733),
       (1733220, now(), 0, false, 'Hazorasp tumani', 'Хазараспский район', 'Khazarasp district', 1733),
       (1733221, now(), 0, false, 'Tuproqqal’a tumani', 'Тупроккалинский район', 'Tuproqqala district', 1733),
       (1733223, now(), 0, false, 'Xonqa tumani', 'Хонкинский район', 'Khonka district', 1733),
       (1733226, now(), 0, false, 'Xiva tumani', 'Хивинский район', 'Khiva district', 1733),
       (1733230, now(), 0, false, 'Shovot tumani', 'Шаватский район', 'Shovot district', 1733),
       (1733233, now(), 0, false, 'Yangiariq tumani', 'Янгиарикский район', 'Yangiariq district', 1733),
       (1733236, now(), 0, false, 'Yangibozor tumani', 'Янгибазарский район', 'Yangibozor district', 1733),
       (1733401, now(), 0, false, 'Urganch shahri', 'Ургенч город', 'Urgench city', 1733),
       (1733406, now(), 0, false, 'Xiva shahri', 'Хива город', 'Khiva city', 1733),
       (1733407, now(), 0, false, 'Pitnak shahri', 'Питнак город', 'Pitnak city', 1733);
INSERT INTO districts("id", "created_at", "created_by", "deleted", "name_uz", "name_ru", "name_en", "region_id")
VALUES (1735204, now(), 0, false, 'Amudaryo tumani', 'Амударьинский район', 'Amudarya district', 1735),
       (1735207, now(), 0, false, 'Beruniy tumani', 'Берунийский район', 'Beruniy district', 1735),
       (1735209, now(), 0, false, 'Bo‘zatov tumani', 'Бозатауский район', 'Bozatov district', 1735),
       (1735211, now(), 0, false, 'Qorao‘zak tumani', 'Караузякский район', 'Karaozak district', 1735),
       (1735212, now(), 0, false, 'Kegeyli tumani', 'Кегейлийский район', 'Kegeyli district', 1735),
       (1735215, now(), 0, false, 'Qo‘ng‘irot tumani', 'Кунградский район', 'Kungrad district', 1735),
       (1735218, now(), 0, false, 'Qanliko‘l tumani', 'Канлыкульский район', 'Kanlikul district', 1735),
       (1735222, now(), 0, false, 'Mo‘ynoq tumani', 'Муйнакский район', 'Muynak district', 1735),
       (1735225, now(), 0, false, 'Nukus tumani', 'Нукусский район', 'Nukus district', 1735),
       (1735228, now(), 0, false, 'Taxiatosh tumani', 'Тахиаташский район', 'Takhiatash district', 1735),
       (1735230, now(), 0, false, 'Taxtako‘pir tumani', 'Тахтакупырский район', 'Takhtakupir district', 1735),
       (1735233, now(), 0, false, 'To‘rtko‘l tumani', 'Турткульский район', 'Turtkul district', 1735),
       (1735236, now(), 0, false, 'Xo‘jayli tumani', 'Ходжейлийский район', 'Khojayli district', 1735),
       (1735240, now(), 0, false, 'Chimboy tumani', 'Чимбайский район', 'Chimbay district', 1735),
       (1735243, now(), 0, false, 'Shumanay tumani', 'Шуманайский район', 'Shumanay district', 1735),
       (1735250, now(), 0, false, 'Ellikqal’a tumani', 'Элликкалинский район', 'Ellikkala district', 1735),
       (1735401, now(), 0, false, 'Nukus shahri', 'Нукус город', 'Nukus city', 1735);

