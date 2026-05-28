insert into voc_pay_sale(id, user_id, item_id, item_name, item_type, pay_price, status)
values (1, 1, 1862778655203909633, '增加500单词上限', 1, 8.0, 0);

insert into voc_pay_sale(id, user_id, item_id, item_name, item_type, pay_price, status)
values (2, 1, 1862832354781495298, '补签卡', 3, 5.0, 0);

insert into voc_pay_sale(id, user_id, item_id, item_name, item_type, pay_price, status)
values (3, 2, 1862845545695608833, 'LVL9', 2, 9.0, 0);

insert into voc_pay_sale(id, user_id, item_id, item_name, item_type, pay_price, status)
values (4, 2, 1862778655203909633, '增加500单词上限', 1, 8.0, 1);

insert into user_voc_bound_statistics(id, user_id, free, exchange, pay, total, occupied, available)
values (1, 1, 20, 200, 500, 1320, 300, 820);

insert into user(id,  nick_name, statement, level_name, level_value, level_date,  has_sign_card)
values (2, 'test', 'test', 'LVL7', 7, '2018-01-01', 0)
