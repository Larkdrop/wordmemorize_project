insert into material_edits_log(id, change_type, operation, target_id, change_content)
values (1, 1, 1, null, '{"bookCount":10,"categoryName":"c100","id":100,"status":1}');
insert into material_edits_log(id, change_type, operation, target_id, change_content)
values (2, 1, 1, null, '{"bookCount":20,"categoryName":"c200","id":200,"status":1}');
insert into material_edits_log(id, change_type, operation, target_id, change_content)
values (3, 2, 1, null, '{"author":"author 20","bcId":100,"chapterCount":0,"id":20,"isbn":"isbn 20","name":"voc 500","publisher":"publisher 20","vocCount":500}');
insert into material_edits_log(id, change_type, operation, target_id, change_content)
values (4, 2, 1, null, '{"author":"author 10","bcId":100,"chapterCount":0,"id":10,"isbn":"isbn 10","name":"voc 100","publisher":"publisher 10","vocCount":100}');

insert into material_edits_log(id, change_type, operation, target_id, change_content)
values (5, 1, 2, 251, null);
insert into material_edits_log(id, change_type, operation, target_id, change_content)
values (6, 2, 2, 100, null);

insert into material_edits_log(id, change_type, operation, target_id, change_content)
values (7, 1, 3, null, '{"bookCount":25,"categoryName":"c200","id":200,"status":0}');
insert into material_edits_log(id, change_type, operation, target_id, change_content)
values (8, 2, 3, null, '{"author":"author 10","bcId":100,"chapterCount":0,"id":10,"isbn":"isbn 10","name":"voc 200","publisher":"publisher 10","vocCount":200}');


insert into material_edits_log(id, change_type, operation, target_id, change_content)
values (9, 1, 4, null, '{id:251, "status":1}');

insert into material_edits_log(id, change_type, operation, target_id, change_content)
values (10, 2, 4, null, '{id:21, "status":0}');
