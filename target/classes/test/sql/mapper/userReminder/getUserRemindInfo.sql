INSERT INTO `sys_config`(id, config_code, content) VALUES (4, 'remind:condition', '{\"description\":\"三天及3天以上\",\"expr\":\"#days >= 3 && #span > 5\"}');

insert into user_remind(id, user_id, sys_status, message_status, remind_time, message_config_code, user_name, phone_number) values (2, 2, 1, 1, '21:30', 'remind:condition', '邓太阿', '173xxxxxxxx');
