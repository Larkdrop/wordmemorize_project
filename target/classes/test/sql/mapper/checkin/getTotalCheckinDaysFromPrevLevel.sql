insert into user(id, nick_name, level_name, level_value, level_date) values(1, 'aaa', 'LVL1', 1, '2010-01-01');
insert into user(id, nick_name, level_name, level_value, level_date) values(2, 'bbb', 'LVL5', 5, '2020-05-15');
insert into user(id, nick_name, level_name, level_value, level_date) values(3, 'ccc', 'LVL9', 9, '2020-05-20');

insert into user_checkin(id, user_id, sign_date, stick_no, type) values(2, 1, '2010-01-03', 2, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(3, 1, '2010-01-10', 3, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(4, 1, '2020-01-11', 3, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(5, 1, '2020-01-12', 3, 1);

insert into user_checkin(id, user_id, sign_date, stick_no, type) values(6, 2, '2019-05-11', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(7, 2, '2020-05-12', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(8, 2, '2020-05-15', 2, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(9, 2, '2020-06-20', 3, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(10, 2, '2020-06-21', 3, 1);


insert into user_checkin(id, user_id, sign_date, stick_no, type) values(11, 3, '2020-05-11', 1, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(12, 3, '2020-05-19', 2, 1);
insert into user_checkin(id, user_id, sign_date, stick_no, type) values(13, 3, '2020-05-20', 2, 1);

