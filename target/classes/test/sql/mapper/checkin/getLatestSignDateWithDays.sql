insert into user(id, nick_name, level_name, level_value, level_date) values(1, 'aaa', 'LVL1', 1, '2010-01-01');
insert into user(id, nick_name, level_name, level_value, level_date) values(2, 'bbb', 'LVL5', 5, '2020-05-15');
insert into user(id, nick_name, level_name, level_value, level_date) values(3, 'ccc', 'LVL9', 9, '2020-01-20');
insert into user(id, nick_name, level_name, level_value, level_date) values(4, 'ddd', 'LVL9', 9, '2020-01-20');

insert into user_checkin(id, user_id, sign_date, stick_no, type) values(1, 1, '2010-01-03', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(2, 1, '2010-01-10', 2, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(3, 1, '2020-01-11', 2, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(4, 1, '2020-01-12', 2, 1);

insert into user_checkin(id, user_id, sign_date, stick_no, type) values(5, 2, '2020-01-03', 2, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(6, 2, '2020-01-10', 3, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(7, 2, '2020-01-11', 3, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(8, 2, '2020-05-15', 4, 1);


insert into user_checkin(id, user_id, sign_date, stick_no, type) values(9, 3, '2020-01-03', 2, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(10, 3, '2020-01-10', 3, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(11, 3, '2020-01-11', 3, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(12, 3, '2020-05-15', 4, 1);

insert into user_checkin(id, user_id, sign_date, stick_no, type) values(13, 4, '2020-01-03', 2, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(14, 4, '2020-01-10', 3, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(15, 4, '2020-01-11', 3, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(16, 4, '2020-01-15', 4, 1);
