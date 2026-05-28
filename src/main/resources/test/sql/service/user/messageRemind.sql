insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number)
values (1, 1, 1, 1, '15:59', 'remind:condition', '曹长卿', '173xxxxxxxx');

insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number)
values (2, 2, 1, 1, '15:58', 'remind:condition', '邓太阿', '173xxxxxxxx');

insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number)
values (3, 3, 1, 1, '15:58', 'remind:condition', '李淳罡', '173xxxxxxxx');

insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number)
values (4, 4, 1, 1, '15:58', 'remind:condition', '南宫仆射', '173xxxxxxxx');

insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number)
values (5, 5, 1, 1, '15:58', 'remind:condition', '洛阳', '173xxxxxxxx');

insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number)
values (6, 6, 1, 1, '15:58', 'remind:condition', '徐彦兵', '173xxxxxxxx');

insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number)
values (7, 7, 1, 0, '15:55', 'remind:condition', '温华', '173xxxxxxxx');

insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number)
values (8, 8, 1, 1, '15:56', 'remind:condition', '小乞儿', '173xxxxxxxx');

insert into user_checkin(id, user_id, sign_date, stick_no, type) values (1, 1, '2025-04-21', 1, 1); # 未签到
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (2, 2, '2025-04-22', 1, 1); # 已签到
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (3, 3, '2025-04-21', 1, 1); # 未签到
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (4, 3, '2025-04-20', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (5, 3, '2025-04-19', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (6, 4, '2025-04-21', 1, 1); # 未签到
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (7, 4, '2025-04-20', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (8, 4, '2025-04-19', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (9, 4, '2025-04-18', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (10, 4, '2025-04-17', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (11, 4, '2025-04-16', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (12, 5, '2025-04-21', 1, 1); # 未签到
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (13, 5, '2025-04-20', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (14, 5, '2025-04-19', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (15, 5, '2025-04-18', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (16, 6, '2025-04-21', 1, 1); # 未签到
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (17, 6, '2025-04-20', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (18, 6, '2025-04-19', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (19, 6, '2025-04-18', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values (20, 8, '2025-04-18', 1, 1);

insert into user_remind_message(id, user_id, phone_number, send_date) values (1, 1, '173xxxxxxxx', '2025-04-20'); # 一周之内已经发送
insert into user_remind_message(id, user_id, phone_number, send_date) values (2, 3, '173xxxxxxxx', '2025-04-24');# 一周之内未发送
insert into user_remind_message(id, user_id, phone_number, send_date) values (3, 4, '173xxxxxxxx', '2025-03-25');# 一周之内未发送
insert into user_remind_message(id, user_id, phone_number, send_date) values (4, 5, '173xxxxxxxx', '2025-04-21'); # 一周之内未发送

insert into user_checkin_statistics(id, user_id, total_days, max_continuous_days, cur_continuous_days, total_time, max_continuous_start_date, cur_continuous_start_date)
values (1, 1, 10, 5, 3, '2025-02-25', '2025-02-25');
insert into user_checkin_statistics(id, user_id, total_days, max_continuous_days, cur_continuous_days, total_time, max_continuous_start_date, cur_continuous_start_date)
values (2, 2, 10, 5, 3, 1, '2025-02-25', '2025-02-25');
insert into user_checkin_statistics(id, user_id, total_days, max_continuous_days, cur_continuous_days, total_time,max_continuous_start_date, cur_continuous_start_date)
values (3, 3, 10, 5, 3, 1,'2025-02-25', '2025-04-19'); # 当前连续签到天数=3
insert into user_checkin_statistics(id, user_id, total_days, max_continuous_days, cur_continuous_days, total_time,max_continuous_start_date, cur_continuous_start_date)
values (4, 4, 10, 5, 6, 1, '2025-02-25', '2025-04-16'); # 当前连续签到天数 > 3
insert into user_checkin_statistics(id, user_id, total_days, max_continuous_days, cur_continuous_days, total_time,max_continuous_start_date, cur_continuous_start_date)
values (5, 5, 10, 5, 4, 1, '2025-02-25', '2025-04-18');
insert into user_checkin_statistics(id, user_id, total_days, max_continuous_days, cur_continuous_days, total_time,max_continuous_start_date, cur_continuous_start_date)
values (6, 6, 10, 5, 10, 1, '2025-02-25', '2025-02-25');
insert into user_checkin_statistics(id, user_id, total_days, max_continuous_days, cur_continuous_days, total_time,max_continuous_start_date, cur_continuous_start_date)
values (7, 8, 10, 5, 1, 1, '2025-02-25', '2025-04-18');

insert into user_rev_statistics(id, user_id, voc_new_count, voc_review_count, total_count, forget_count, uncertain_count, review_date, study_time, known_count, simple_count)
values (1, 5, 10, 10, 10, 10, 10, '2025-04-22', 10, 10, 10);
