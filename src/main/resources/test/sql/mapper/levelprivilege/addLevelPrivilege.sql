insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type, require_voc_bound, free_count)
values(1, 2, 1, '已选单词', '你可以在该列表查看全部已选单词，今日复习单词以及熟知单词，不想复习单词', 'choose:list', 1,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(2, 3, 2, '词书进度', '你可以在该列表当前所选书籍中未选和已选单词数，以及一般，熟悉，不熟，未选的单词数量', 'current:book', 1,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(3, 4, 3, '收藏单词', '你可以收藏自己感兴趣的单词', 'my:favorite', 1,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(4, 4, 3, '标识熟知', '你可对单词标识熟知，被标识熟知的单词将在很长一段时间不再安排复习', 'review:mark:familiar', 1, 0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(5, 5, 4, '自建释义', '你可以自己创建单词释义，并在查看单词详情时看到该释义', 'create:my:meaning', 1,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(6, 6, 5, '自建例句', '你可以自己创建单词释义，并在查看单词详情时看到该释义', 'create:my:example', 5,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(7, 7, 6, '导出excel', '你可以选择需要的单词都出成excel', 'output:excel', 2, 0, 10);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(8, 7, 6, '列表中文', '你可以在选词列表中直接查看中文释义', 'book:voc:meaning', 1, 0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(9, 8, 7, '日历数据', '你可以查看日历中最近1天学习的单词，以及这些单词的记忆反馈', 'calender:date:1', 1,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(10, 9, 8, '批量收藏', '你可以一次收藏感兴趣的多个单词', 'my:favorite:bulk', 1,0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(11, 10, 9, '防遗忘自动签到', '开启后，即使你忘了签到系统会自动签到', 'auto:sign', 1,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(12, 10, 9, '日历数据', '你可以查看日历中最近5天学习的单词，以及这些单词的记忆反馈', 'calender:date:5', 1,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(13, 11, 10, '英中回顾', '你可以在完成当天复习任务后使用英中模式自由回顾', 'review:mode:en-ch', 1, 0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(14, 12, 11, '批量熟知', '你可以一次标识多个指定单词在很长一段时间不安排复习', 'review:mark:familiar:bulk', 1,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(15, 12, 11, '日历数据', '你可以查看日历中最近10天学习的单词，以及这些单词的记忆反馈', 'calender:date:10', 1, 0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(16, 13, 12, '单选回顾', '你可以对学习过的单词使用单选题回顾', 'review:single:choice', 1, 0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(17, 13, 12, '填空回顾', '你可以对学习过的单词使用选词填空题题回顾', 'review:fill:word', 1,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(18, 14, 13, '日历数据', '你可以查看日历中最近30天学习的单词，以及这些单词的记忆反馈', 'calender:date:30', 1, 0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(19, 14, 13, '暂停单词', '你可以暂停某个单词的复习，暂停后单词将保留记忆历史，但不再安排复习', 'review:word:stop', 1, 0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(20, 15, 14, '标不想背', '你可以对一些特定单词标不想背，包括：人名，地名，缩写，专有名词等，标不想背的单词选词时不会被选中', 'review:not:remember', 1,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(21, 15, 14, '日历数据', '你可以查看日历中最近60天学习的单词，以及这些单词的记忆反馈', 'calender:date:60', 1,  0, 0);

insert into level_privilege(id, level_id, level_value, privilege_name, description, privilege_code, use_type,require_voc_bound, free_count)
values(22, 16, 15, 'AI阅读', 'AI阅读功能会针对选中的单词编撰为一篇英语文章，辅助你在实际语境中巩固单词记忆', 'review:ai:read', 1, 10, 10);
