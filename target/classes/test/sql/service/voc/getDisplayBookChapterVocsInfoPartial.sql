insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (111, 11, 1, 1, 'book1', 'chapter1', 'voc1');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (112, 11, 1, 2, 'book1', 'chapter1', 'voc2');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (113, 11, 1, 3, 'book1', 'chapter1', 'voc3');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (114, 11, 1, 4, 'book1', 'chapter1', 'voc4');

insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (115, 11, 2, 5, 'book1', 'chapter2', 'voc5');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (116, 11, 2, 6, 'book1', 'chapter2', 'voc6');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (117, 11, 2, 7, 'book1', 'chapter2', 'voc7');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (118, 11, 2, 8, 'book1', 'chapter2', 'voc8');

insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (1, 1, 1, 1, 1, '2015-01-01', 1, 1, 1, 1);
insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (2, 3, 1, 1, 1, '2015-01-01', 1, 1, 1, 1);
insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (3, 4, 1, 1, 1, '2015-01-01', 1, 1, 1, 1);
insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (4, 5, 1, 1, 1, '2015-01-01', 1, 1, 1, 1);
insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (5, 6, 1, 1, 1, '2015-01-01', 1, 1, 1, 1);
insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (6, 7, 1, 1, 1, '2015-01-01', 1, 1, 1, 1);
insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (7, 8, 1, 1, 1, '2015-01-01', 1, 1, 1, 1);


insert into user_not_remember(id, user_id, book_id, voc_id) values (10, 1, 1, 6);
insert into user_not_remember(id, user_id, book_id, voc_id) values (11, 1, 1, 5);
insert into user_not_remember(id, user_id, book_id, voc_id) values (12, 1, 1, 8);

insert into voc_meaning(id,voc_id, type, inter_content)values (1, 1, 'n', 'voc1 n');
insert into voc_meaning(id,voc_id, type, inter_content)values (2, 1, 'adj', 'voc1 adj');
insert into voc_meaning(id,voc_id, type, inter_content)values (3, 2, 'prop', 'voc2 prop');
insert into voc_meaning(id,voc_id, type, inter_content)values (4, 3, 'adv', 'voc3 adv');
insert into voc_meaning(id,voc_id, type, inter_content)values (5, 4, 'adv', 'voc4 adv');
insert into voc_meaning(id,voc_id, type, inter_content)values (6, 4, 'v', 'voc4 v');
insert into voc_meaning(id,voc_id, type, inter_content)values (7, 4, 'n', 'voc4 n');
insert into voc_meaning(id,voc_id, type, inter_content)values (8, 5, 'n', 'voc5 n');
insert into voc_meaning(id,voc_id, type, inter_content)values (9, 6, 'adj', 'voc6 adj');
insert into voc_meaning(id,voc_id, type, inter_content)values (10, 6, 'prop', 'voc6 prop');
insert into voc_meaning(id,voc_id, type, inter_content)values (11, 6, 'adv', 'voc6 adv');
insert into voc_meaning(id,voc_id, type, inter_content)values (12, 7, 'adv', 'voc7 adv');
insert into voc_meaning(id,voc_id, type, inter_content)values (13, 8, 'v', 'voc8 v');
insert into voc_meaning(id,voc_id, type, inter_content)values (14, 8, 'n', 'voc8 n');
