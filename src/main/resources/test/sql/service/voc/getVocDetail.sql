insert into voc(id, content, uk_phonetic, us_phonetic, us_pronounciation, uk_pronounciation)
values (11, 'voc1', '[uk]', '[us]', 'voc1-us', 'voc1-uk');

insert into voc_meaning(id, voc_id, type, inter_content) values (11, 11, 'n', 'voc1 n');
insert into voc_meaning(id, voc_id, type, inter_content) values (12, 11, 'v', 'voc1 v');

insert into example_sentence(id, voc_id, content, meaning) values (11, 11, 'voc1 sentence', 'voc1 example');
insert into user_voc_sentence(id, user_id, voc_id, voc_content, sentence, meaning)
values (11, 1, 11, 'voc1', 'user voc1 sentence', 'user voc1 example');

insert into user_voc_rev(id, voc_id, user_id) values (1, 11, 1);

insert into voc(id, content, uk_phonetic, us_phonetic, us_pronounciation, uk_pronounciation)
values (12, 'voc2', '[uk]', '[us]', 'voc2-us', 'voc2-uk');

insert into voc_meaning(id, voc_id, type, inter_content) values (13, 12, 'adj', 'voc2 adj');
insert into voc_meaning(id, voc_id, type, inter_content) values (14, 12, 'prep', 'voc2 prep');

insert into example_sentence(id, voc_id, content, meaning) values (12, 12, 'voc2', 'voc2 sentence');
insert into user_voc_sentence(id, user_id, voc_id, voc_content, sentence, meaning)
values (12, 1, 12, 'voc2', 'user voc2 sentence', 'user voc2 example');

insert into user_not_remember(id, voc_id, user_id) values (1, 12, 1);
