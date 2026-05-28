insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (1, 1, null, 1, 'book-1', null, 'voc1');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (2, 1, null, 2, 'book-1', null, 'voc2');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (3, 2, null, 3, 'book-2', null, 'voc3');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (4, 2, null, 4, 'book-2', null, 'voc7');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (5, 3, null, 5, 'book-3', null, 'voc4');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (6, 4, null, 6, 'book-4', null, 'voc5');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (7, 4, null, 7, 'book-4', null, 'voc6');


insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (2, 1, 1, 1.3, 8, '2025-05-15', 0, 2, 0, 2);
insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (3, 2, 1, 1.3, 8, '2025-05-15', 0, 2, 0, 2);
insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (4, 3, 1, 1.3, 8, '2025-05-15', 0, 2, 0, 2);
insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (5, 4, 1, 1.3, 8, '2025-05-15', 0, 2, 0, 2);
insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (6, 5, 1, 1.3, 8, '2025-05-15', 0, 2, 0, 2);
insert into user_voc_rev(id, voc_id, user_id, factor, review_interval, next_review_date, type, familiarity, consecutive_fail_count, total_review)
values (7, 6, 2, 1.3, 8, '2025-05-15', 0, 2, 0, 2);
