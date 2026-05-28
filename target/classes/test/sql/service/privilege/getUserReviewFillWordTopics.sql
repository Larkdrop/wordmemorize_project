insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (1, 1, 'voc1 sub topic1', 1, 100, 'voc1');
insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (2, 1, 'voc2 sub topic1', 2, 101, 'voc2');
insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (3, 1, 'voc3 sub topic1', 3, 102, 'voc3');

insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (4, 2, 'voc1 sub topic2', 1, 100, 'voc1');
insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (5, 2, 'voc4 sub topic1', 2, 103, 'voc4');
insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (6, 2, 'voc8 sub topic1', 3, 107, 'voc8');

insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (7, 3, 'voc5 sub topic1', 1, 104, 'voc5');
insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (8, 3, 'voc6 sub topic1', 2, 105, 'voc6');
insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (9, 3, 'voc7 sub topic1', 3, 106, 'voc7');

insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (10, 4, 'voc8 sub topic2', 1, 107, 'voc8');
insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (11, 4, 'voc9 sub topic1', 2, 108, 'voc9');
insert into review_sub_topic(id, tid, topic_item, sub_topic_number, voc_id, vocabulary)
values (12, 4, 'voc10 sub topic1', 3, 109, 'voc10');

insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (1, 1, 'voc1', null, 1);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (2, 1, 'voc2', null, 2);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (3, 1, 'voc3', null, 3);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (4, 1, 'voc11', null, -1);

insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (5, 2, 'voc1', null, 1);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (6, 2, 'voc4', null, 2);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (7, 2, 'voc8', null, 3);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (8, 2, 'voc12', null, -1);

insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (9, 3, 'voc5', null, 1);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (10, 3, 'voc6', null, 2);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (11, 3, 'voc7', null, 3);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (12, 3, 'voc13', null, -1);

insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (13, 4, 'voc8', null, 1);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (14, 4, 'voc9', null, 2);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (15, 4, 'voc10', null, 3);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (16, 4, 'voc14', null, -1);
