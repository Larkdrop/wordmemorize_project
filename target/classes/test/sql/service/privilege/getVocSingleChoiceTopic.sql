insert into review_topic(id, voc_id, topic_type, vocabulary, topic)
values (1, 100, 1, 'voc1', 'voc1 topic1');
insert into review_topic(id, voc_id, topic_type, vocabulary, topic)
values (2, 100, 1, 'voc1', 'voc1 topic2');
insert into review_topic(id, voc_id, topic_type, vocabulary, topic)
values (3, 101, 1, 'voc2', 'voc2 topic1');
insert into review_topic(id, voc_id, topic_type, vocabulary, topic)
values (4, 102, 1, 'voc3', 'voc3 topic1');

insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (1, 1, 'voc1', 1, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (2, 1, 'voc5', 0, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (3, 1, 'voc6', 0, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (4, 1, 'voc7', 0, null);

insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (5, 2, 'voc1', 1, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (6, 2, 'voc8', 0, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (7, 2, 'voc9', 0, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (8, 2, 'voc10', 0, null);

insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (9, 3, 'voc2', 1, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (10, 3, 'voc11', 0, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (11, 3, 'voc12', 0, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (12, 3, 'voc13', 0, null);

insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (13, 4, 'voc3', 1, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (14, 4, 'voc14', 0, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (15, 4, 'voc15', 0, null);
insert into topic_options(id, tid, item, is_answer, sub_topic_number)
values (16, 4, 'voc16', 0, null);
