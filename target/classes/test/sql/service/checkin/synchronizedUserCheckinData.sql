insert into user(id, nick_name, phone_number, third_party_name, statement, level_date, level_name, level_value, birthday, email, open_id, voc_count_of_day, has_sign_card, last_login_ip, last_login_time)
values(1, '邓太阿', '173xxxxxxxx', '桃花剑神', '杀力天下第一', '2020-01-13', 'LVL5', 5, '1999-01-01', 'XXXX@CSKAOYAN.COM', 1, 20, 1, '192.168.0.1', '1999-01-01 09:02:10');
insert into user(id, nick_name, phone_number, third_party_name, statement, level_date, level_name, level_value, birthday, email, open_id, voc_count_of_day, has_sign_card, last_login_ip, last_login_time)
values(2, '邓太阿弟子', '173xxxxxxxx', '桃花剑神爱徒', '武艺不精', '2020-01-13', 'LVL0', 0, '2025-01-09', 'XXXX@CSKAOYAN.COM', 1, 20, 1, '192.168.0.1', '1999-01-01 09:02:10');

insert into user(id, nick_name, phone_number, third_party_name, statement, level_date, level_name, level_value, birthday, email, open_id, voc_count_of_day, has_sign_card, last_login_ip, last_login_time)
values(3, '李淳罡', '173xxxxxxxx', '剑开天门', '公认最风流', '2020-01-13', 'LVL10', 10, '1000-01-01', 'XXXX@CSKAOYAN.COM', 1, 20, 1, '192.168.0.1', '1999-01-01 09:02:10');

insert into user(id, nick_name, phone_number, third_party_name, statement, level_date, level_name, level_value, birthday, email, open_id, voc_count_of_day, has_sign_card, last_login_ip, last_login_time)
values(4, '隋斜谷', '173xxxxxxxx', '吃剑老祖', '与李淳罡互换一臂', '2020-01-13', 'LVL9', 9, '1000-01-01', 'XXXX@CSKAOYAN.COM', 1, 20, 1, '192.168.0.1', '1999-01-01 09:02:10');

insert into user(id, nick_name, phone_number, third_party_name, statement, level_date, level_name, level_value, birthday, email, open_id, voc_count_of_day, has_sign_card, last_login_ip, last_login_time)
values(13, '曹长卿', '173xxxxxxxx', '风流8斗', '一人攻一城', '2025-01-13', 'LVL12', 12, '1000-01-01', 'XXXX@CSKAOYAN.COM', 1, 20, 1, '192.168.0.1', '1999-01-01 09:02:10');

insert into user_checkin_statistics(id, user_id, total_days, max_continuous_days, cur_continuous_days, total_time, max_continuous_start_date, cur_continuous_start_date)
values (1, 1, 5, 2, 1, 0, '2019-01-01', '2019-01-13');

insert into user_checkin_statistics(id, user_id, total_days, max_continuous_days, cur_continuous_days, total_time, max_continuous_start_date, cur_continuous_start_date)
values (2, 2, 0, 0, 0, 0, null, null);

insert into user_checkin_statistics(id, user_id, total_days, max_continuous_days, cur_continuous_days, total_time, max_continuous_start_date, cur_continuous_start_date)
values (3, 3, 36, 5, 5, 0, '2025-03-08', '2025-03-08');

insert into user_checkin_statistics(id, user_id, total_days, max_continuous_days, cur_continuous_days, total_time, max_continuous_start_date, cur_continuous_start_date)
values (13, 13, 45, 6, 0, 0, '2019-01-08', null);

insert into user_checkin(id, user_id, sign_date, stick_no, type) values (1, 1, '2019-01-01', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (2, 1, '2019-01-02', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (3, 1, '2019-01-08', 2, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (4, 1, '2019-01-11', 3, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (5, 1, '2019-01-13', 4, 1);


-- 生成 190 条 insert 语句
-- 从 2019-01-01 开始连续日期，用户 id 为 3，stick_no 为 8，type 为 1，id 从 100 开始递增
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (50, 3, '2025-01-03', 10, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (51, 3, '2018-01-13', 11, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (52, 3, '2018-01-23', 12, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (53, 3, '2018-02-02', 13, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (54, 3, '2018-02-12', 14, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (55, 3, '2018-02-22', 15, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (56, 3, '2018-03-04', 16, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (57, 3, '2018-03-14', 17, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (58, 3, '2018-03-24', 18, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (59, 3, '2018-04-03', 19, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (60, 3, '2018-04-13', 20, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (61, 3, '2018-04-23', 21, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (62, 3, '2018-05-03', 22, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (63, 3, '2018-05-13', 23, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (64, 3, '2018-05-23', 24, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (65, 3, '2018-06-02', 25, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (66, 3, '2018-06-12', 26, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (67, 3, '2018-06-22', 27, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (68, 3, '2018-07-03', 28, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (69, 3, '2018-07-13', 29, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (70, 3, '2018-07-23', 30, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (71, 3, '2018-08-02', 31, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (72, 3, '2018-08-12', 32, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (73, 3, '2018-08-22', 33, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (74, 3, '2018-09-02', 34, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (75, 3, '2018-09-12', 35, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (76, 3, '2018-09-22', 36, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (77, 3, '2018-10-03', 37, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (78, 3, '2018-10-13', 38, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (79, 3, '2018-10-23', 39, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (100, 3, '2025-01-01', 45, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (101, 3, '2025-03-08', 46, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (102, 3, '2025-03-09', 46, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (103, 3, '2025-03-10', 46, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (104, 3, '2025-03-11', 46, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (105, 3, '2025-03-12', 46, 1);


INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (150, 13, '2018-01-03', 10,1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (151, 13, '2018-01-13', 11,1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (152, 13, '2018-01-23', 12,1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (153, 13, '2018-02-02', 13,1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (154, 13, '2018-02-12', 14, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (155, 13, '2018-02-22', 15, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (156, 13, '2018-03-04', 16, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (157, 13, '2018-03-14', 17, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (158, 13, '2018-03-24', 18, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (159, 13, '2018-04-03', 19, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (160, 13, '2018-04-13', 20, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (161, 13, '2018-04-23', 21, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (162, 13, '2018-05-03', 22, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (163, 13, '2018-05-13', 23, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (164, 13, '2018-05-23', 24, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (165, 13, '2018-06-02', 25, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (166, 13, '2018-06-12', 26, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (167, 13, '2018-06-22', 27, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (168, 13, '2018-07-03', 28, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (169, 13, '2018-07-13', 29, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (170, 13, '2018-07-23', 30, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (171, 13, '2018-08-02', 31, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (172, 13, '2018-08-12', 32, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (173, 13, '2018-08-22', 33, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (174, 13, '2018-09-02', 34, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (175, 13, '2018-09-12', 35, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (176, 13, '2018-09-22', 36, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (177, 13, '2018-10-03', 37, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (178, 13, '2018-10-13', 38, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (179, 13, '2018-10-23', 39, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (180, 13, '2018-11-02', 40, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (181, 13, '2018-11-12', 41, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (182, 13, '2018-11-22', 42, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (183, 13, '2018-12-02', 43, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (184, 13, '2018-12-12', 44, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (185, 13, '2018-12-22', 45, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (200, 13, '2025-01-01', 46, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (201, 13, '2025-03-04', 47, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (202, 13, '2025-03-05', 47, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (203, 13, '2025-03-06', 47, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (204, 13, '2025-03-07', 47, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (205, 13, '2025-03-08', 47, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (206, 13, '2025-03-09', 47, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (207, 13, '2025-03-10', 47, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (208, 13, '2025-03-11', 47, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (209, 13, '2025-03-12', 47, 1);


INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (350, 4, '2018-01-03', 10, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (351, 4, '2018-01-13', 11, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (352, 4, '2018-01-23', 12, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (353, 4, '2018-02-02', 13, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (354, 4, '2018-02-12', 14, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (355, 4, '2018-02-22', 15, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (356, 4, '2018-03-04', 16, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (357, 4, '2018-03-14', 17, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (358, 4, '2018-03-24', 18, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (359, 4, '2018-04-03', 19, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (360, 4, '2018-04-13', 20, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (361, 4, '2018-04-23', 21, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (362, 4, '2018-05-03', 22, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (363, 4, '2018-05-13', 23, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (364, 4, '2018-06-01', 24, 1);
INSERT INTO user_checkin(id, user_id, sign_date, stick_no, type) VALUES (365, 4, '2018-06-02', 24, 1);


insert into user_voc_bound_statistics(id, user_id, free, exchange, pay, total, occupied, available)
values (2, 1, 20, 200, 500, 1320, 521, 599);

insert into user_voc_bound_statistics(id, user_id, free, exchange, pay, total, occupied, available)
values (3, 2, 800, 0, 0, 800, 0, 800);

insert into user_voc_bound_statistics(id, user_id, free, exchange, pay, total, occupied, available)
values (4, 3, 20, 200, 500, 1320, 521, 599);

insert into user_voc_bound_statistics(id, user_id, free, exchange, pay, total, occupied, available)
values (5, 13, 20, 200, 500, 1320, 521, 599);

