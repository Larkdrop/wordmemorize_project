insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (101, 101, 101, 1, 'book1', 'chapter1', 'voc1');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (102, 101, 101, 2, 'book1', 'chapter1', 'voc2');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (103, 101, 102, 3, 'book1', 'chapter2', 'voc3');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (104, 101, 103, 4, 'book1', 'chapter3', 'voc4');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (105, 101, 104, 5, 'book1', 'chapter4', 'voc5');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (106, 101, 104, 6, 'book1', 'chapter4', 'voc6');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (107, 101, 104, 7, 'book1', 'chapter4', 'voc7');
insert into voc_chap_book(id, book_id, chapter_id, voc_id, book_name, chapter_name, voc_name)
values (108, 101, 104, 8, 'book1', 'chapter4', 'voc8');

insert into user_voc_rev(id, voc_id, user_id, review_interval, type)
values (1, 1, 1, 30, 1);
insert into user_voc_rev(id, voc_id, user_id, review_interval, type)
values (2, 2, 1, 6, 1);
insert into user_voc_rev(id, voc_id, user_id, review_interval, type)
values (3, 3, 1, 1, 1);
# insert into user_voc_rev(id, voc_id, user_id, review_interval, type)
# values (4, 5, 1, 0, 0);
insert into user_voc_rev(id, voc_id, user_id, review_interval, type)
values (5, 6, 1, 365, 1);
insert into user_voc_rev(id, voc_id, user_id, review_interval, type)
values (6, 7, 1, 390, 1);
insert into user_voc_rev(id, voc_id, user_id, review_interval, type)
values (7, 8, 1, 390, 2);


# insert into voc_books(id, bc_id, bc_name, voc_count, chapter_count)
# values (101, 800, 'bc1', 8, 4);
