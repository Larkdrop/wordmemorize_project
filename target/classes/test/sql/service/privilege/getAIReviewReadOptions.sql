insert into user_voc_ai_situation(id, name, status, description)
values (1, '小初高', 1, '适合小学，初中，高中学生');
insert into user_voc_ai_situation(id, name, status, description)
values (2, '故事', 1, '故事短文');
insert into user_voc_ai_situation(id, name, status, description)
values (3, '对话', 1, '短篇对话');

insert into user_voc_ai_situation_option(id, situation_id, name, description)
values (1, 1, '小学', '适合小学生，贴近小学教材');
insert into user_voc_ai_situation_option(id, situation_id, name, description)
values (2, 1, '初中', '适合初中生, 贴近初中教材');
insert into user_voc_ai_situation_option(id, situation_id, name, description)
values (3, 1, '高中', '适合高中生, 贴近高中教材');

insert into user_voc_ai_situation_option(id, situation_id, name, description)
values (4, 2, '传奇故事', '');
insert into user_voc_ai_situation_option(id, situation_id, name, description)
values (5, 2, '童话故事', '');
insert into user_voc_ai_situation_option(id, situation_id, name, description)
values (6, 2, '科幻故事', '');
insert into user_voc_ai_situation_option(id, situation_id, name, description)
values (7, 2, '历史故事', '');
insert into user_voc_ai_situation_option(id, situation_id, name, description)
values (8, 2, '爱情故事', '');

insert into user_voc_ai_situation_option(id, situation_id, name, description)
values (9, 3, '日常对话', '');
insert into user_voc_ai_situation_option(id, situation_id, name, description)
values (10, 3, '旅游对话', '');
insert into user_voc_ai_situation_option(id, situation_id, name, description)
values (11, 3, '学术对话', '');
