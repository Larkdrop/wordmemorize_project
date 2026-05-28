insert into user_rev_log(id, user_id, voc_id, voc_content, review_interval, last_review_interval, review_type, time, review_date)
values (1, 1, 1, 'aaa', 1, 0, 2, 6000, '2010-01-01');
insert into user_rev_log(id, user_id, voc_id, voc_content, review_interval, last_review_interval, review_type, time, review_date)
values (2, 1, 2, 'bbb', 1, 0, 2, 6000, '2010-01-12');
insert into user_rev_log(id, user_id, voc_id, voc_content, review_interval, last_review_interval, review_type, time, review_date)
values (3, 1, 3, 'ccc', 1, 0, 2, 6000, '2010-01-03');

insert into user_rev_log(id, user_id, voc_id, voc_content, review_interval, last_review_interval, review_type, time, review_date)
values (4, 2, 2, 'bbb', 6, 1, 2, 8000, '2010-02-11');
insert into user_rev_log(id, user_id, voc_id, voc_content, review_interval, last_review_interval, review_type, time, review_date)
values (5, 2, 3, 'ccc', 1, 0, 2, 6000, '2010-05-15');
insert into user_rev_log(id, user_id, voc_id, voc_content, review_interval, last_review_interval, review_type, time, review_date)
values (6, 2, 4, 'ddd', 6, 1, 2, 8000, '2010-05-15');


insert into user_rev_log(id, user_id, voc_id, voc_content, review_interval, last_review_interval, review_type, time, review_date)
values (7, 3, 1, 'aaa', 6, 1, 2, 8000, '2010-09-20');
insert into user_rev_log(id, user_id, voc_id, voc_content, review_interval, last_review_interval, review_type, time, review_date)
values (8, 3, 2, 'bbb', 1, 0, 2, 6000, '2010-09-20');
insert into user_rev_log(id, user_id, voc_id, voc_content, review_interval, last_review_interval, review_type, time, review_date)
values (9, 3, 4, 'ddd', 6, 1, 2, 8000, '2010-09-20');


insert into voc_meaning(id, voc_id, type, inter_content) values (1, 1, 'n.',  'aaa n');
insert into voc_meaning(id, voc_id, type, inter_content) values (2, 1, 'prop.', 'aaa prop');
insert into voc_meaning(id, voc_id, type, inter_content) values (3, 1, 'adv.', 'aaa adv');

insert into voc_meaning(id, voc_id, type, inter_content) values (4, 2, 'n.',  'bbb n');
insert into voc_meaning(id, voc_id, type, inter_content) values (5, 2, 'verb.', 'bbb verb');
insert into voc_meaning(id, voc_id, type, inter_content) values (6, 2, 'adv.', 'aaa adv');

insert into voc_meaning(id, voc_id, type, inter_content) values (7, 3, 'adj.',  'ccc adj');
insert into voc_meaning(id, voc_id, type, inter_content) values (8, 3, 'conj.', 'ccc conj');

insert into voc_meaning(id, voc_id, type, inter_content) values (9, 4, 'int.', 'ddd int');
