insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (1, 1, 100, 'voc1', 0, '2025-03-04');
insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (2, 1, 200, 'voc2', 1, '2025-03-04');
insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (3, 1, 300, 'voc3', 2, '2025-03-04');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (4, 2, 100, 'voc1', 2, '2025-02-28');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (5, 2, 200, 'voc2', 3, '2025-03-01');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (6, 2, 300, 'voc3', 4, '2025-03-04');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (7, 3, 100, 'voc1', 2, '2025-02-21');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (8, 3, 200, 'voc2', 3, '2025-02-28');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (9, 3, 300, 'voc3', 4, '2025-03-04');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (10, 4, 100, 'voc1', 2, '2025-02-02');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (11, 4, 200, 'voc2', 3, '2025-02-17');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (12, 4, 300, 'voc3', 4, '2025-03-04');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (13, 5, 100, 'voc1', 0, '2025-01-04');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (14, 5, 200, 'voc2', 2, '2025-02-02');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_type, review_date)
values (15, 5, 300, 'voc3', 2, '2025-03-04');

insert into voc_meaning(id, voc_id, type, inter_content)
values (16, 100, 'n', 'voc1 n');
insert into voc_meaning(id, voc_id, type, inter_content)
values (17, 100, 'v', 'voc1 v');
insert into voc_meaning(id, voc_id, type, inter_content)
values (18, 200, 'adj', 'voc2 adj');
insert into voc_meaning(id, voc_id, type, inter_content)
values (19, 300, 'adv', 'voc3 adv');

insert into user(id,nick_name, level_name, level_value, level_date)  values (1, '邓太阿', 'LVL7', 7, '2025-03-04');
insert into user(id,nick_name, level_name, level_value, level_date)  values (2, '李淳罡', 'LVL9', 9, '2025-03-04');
insert into user(id,nick_name, level_name, level_value, level_date)  values (3, '南宫仆射', 'LVL11', 11, '2025-03-04');
insert into user(id,nick_name, level_name, level_value, level_date)  values (4, '徐凤年', 'LVL13', 13, '2025-03-04');
insert into user(id,nick_name, level_name, level_value, level_date)  values (5, '轩辕青锋', 'LVL14', 14, '2025-03-04');
