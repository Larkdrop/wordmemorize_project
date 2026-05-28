INSERT INTO `sys_config`(id, config_code, content) VALUES (4, 'remind:condition', '{\"description\":\"三天及3天以上\",\"expr\":\"#days >= 3 && #span > 5\"}');

insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number) values (2, 2, 1, 1, '21:30', 'remind:condition', '邓太阿', '173xxxxxxxx');
insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number) values (3, 3, 1, 1, '21:10', 'remind:condition', '拓跋菩萨', '173xxxxxxxx');
insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number) values (4, 4, 1, 1, '20:30', 'remind:condition', '李淳罡', '173xxxxxxxx');
insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number) values (5, 5, 1, 1, '20:59', 'remind:condition', '天人', '173xxxxxxxx');
insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number) values (6, 6, 1, 1, '21:15', 'remind:condition', '南宫仆射', '173xxxxxxxx');
insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number) values (7, 7, 1, 1, '21:20', 'remind:condition', '裴南苇', '173xxxxxxxx');
