
insert into user_checkin_statistics(id, user_id, total_time) values (1, 1, 40000);

insert into user_rev_log(id, user_id, voc_id, updated_time, time, review_type, last_factor, review_date)
values (1, 1, 1,  '2025-01-01 00:00:00', 100, 0, null, '2025-01-01');
insert into user_rev_log(id, user_id, voc_id, updated_time, time, review_type, last_factor, review_date)
values (2, 1, 2, '2025-01-01 00:00:00', 200, 1, 2.1, '2025-01-01');
insert into user_rev_log(id, user_id, voc_id,  updated_time, time, review_type, last_factor, review_date)
values (3, 1, 3, '2025-02-01 13:14:15', 300, 2, null, '2025-02-01');
insert into user_rev_log(id, user_id, voc_id, updated_time, time, review_type, last_factor, review_date)
values (4, 1, 4, '2025-02-01 13:15:15', 700, 3, 2.2, '2025-02-01');
insert into user_rev_log(id, user_id, voc_id, updated_time, time, review_type, last_factor, review_date)
values (5, 1, 1,  '2025-02-02 13:14:15', 400, 2, 3, '2025-02-02');
insert into user_rev_log(id, user_id, voc_id, updated_time, time, review_type, last_factor, review_date)
values (6, 1, 2, '2025-02-02 10:14:15', 400, 2, 2, '2025-02-02');
insert into user_rev_log(id, user_id, voc_id, updated_time, time, review_type,last_factor, review_date)
values (7, 1, 5,  '2025-04-01 13:14:15', 1000, 2, null, '2025-04-01');
insert into user_rev_log(id, user_id, voc_id, updated_time, time, review_type, last_factor, review_date)
values (8, 1, 6, '2025-04-01 19:14:15', 1000, 1, 2, '2025-04-01');

insert into user_rev_statistics(id, user_id, study_time, review_date, updated_time, total_count, voc_new_count, voc_review_count, forget_count, uncertain_count, known_count, simple_count)
values (1, 1, 300, '2025-01-01', '2025-01-01 20:00:00', 2, 1, 1, 1, 1, 0, 0);
insert into user_rev_statistics(id, user_id, study_time, review_date, updated_time, total_count, voc_new_count, voc_review_count, forget_count, uncertain_count, known_count, simple_count)
values (2, 1,  1000, '2025-02-01', '2025-02-01 12:00:00', 2,1,1,0,0,1,1);
insert into user_rev_statistics(id, user_id,  study_time, review_date, updated_time, total_count, voc_new_count, voc_review_count, forget_count, uncertain_count, known_count, simple_count)
values (3, 1,  800, '2025-02-02', '2025-02-02 12:00:00', 2, 0, 2, 0, 0, 2, 0);
insert into user_rev_statistics(id, user_id,  study_time, review_date, updated_time, total_count, voc_new_count, voc_review_count, forget_count, uncertain_count, known_count, simple_count)
values (4, 1, 2000, '2025-04-01', '2025-04-01 13:14:15', 2, 1,1, 0, 1,1, 0);


insert into user_voc_rev(id, voc_id, user_id, updated_time) values (1, 1, 1,'2025-01-01 20:00:00');
insert into user_voc_rev(id, voc_id, user_id, updated_time) values (2, 2, 1,'2025-01-01 22:00:00');
insert into user_voc_rev(id, voc_id, user_id, updated_time) values (3, 3, 1, '2025-01-01 13:00:00');
insert into user_voc_rev(id, voc_id, user_id, updated_time) values (4, 4, 1, '2025-01-01 09:00:00');
