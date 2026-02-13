-- 管理员


/**
  写入一个学院,两个大类,三个专业
 */
insert into rec_college(id, name) VALUES (1111111111111111111,'计算机与控制工程学院');
insert into rec_broad(id, name, college_id) VALUES (1211111111111111111,'计算机类',1111111111111111111),
                                                   (1211111111111111112,'电子信息类',1111111111111111111);
insert into rec_major(id, name, broad_id) values (1311111111111111111,'软件工程',1211111111111111111),
                                                 (1311111111111111112,'计算机科学与技术',1211111111111111111),
                                                 (1311111111111111113,'大数据科学',1211111111111111111);
/**
  写入一个大类的加分规则
 */
insert into rec_count_rule(id, name, proportion, broad_id) VALUES (1411111111111111111,'加权成绩',0.75,1211111111111111111),
                                                                  (1411111111111111112,'综合成绩',0.25,1211111111111111111);
/**
  写入管理员,导员,学生用户各一个
  注意测试密码为未加密的临时密码
 */
insert into rec_user(id, account, password, name, role, tea_adm_college_id)
         VALUES (1511111111111111111,'admin1','admin1','管理员1号','admin',1111111111111111111);
insert into rec_user(id, account, password, name, role, tea_adm_college_id)
         VALUES (1511111111111111112,'teacher1','teacher1','导员1号','teacher',1111111111111111111);
insert into rec_user(id, account, password, name, course, role, stu_major_id)
         VALUES (1511111111111111113,'student1','student1','学生1号',75.33,'student',1311111111111111111);
insert into rec_user(id, account, password, name, course, role, stu_major_id)
VALUES (1511111111111111114,'student2','student2','学生2号',78.11,'student',1311111111111111112);
/**
  写入用户和大类的关联表
 */
insert into rec_user_to_broad(id, user_id, broad_id) VALUES (1611111111111111111,1511111111111111112,1211111111111111111),
                                                            (1611111111111111112,1511111111111111112,1211111111111111112),
                                                            (1611111111111111113,1511111111111111113,1211111111111111111);
insert into rec_user_to_broad(id, user_id, broad_id) VALUES (1611111111111111114,1511111111111111114,1211111111111111112);
/**
  写入指标点和指标点关系
 */
insert into rec_node(id, name) VALUES (1611111111111111111,'外语能力');
insert into rec_rela(id, node_id, broad_id, level)
         VALUES (1711111111111111111,1611111111111111111,1211111111111111111,0);
insert into rec_node(id, name) VALUES (1611111111111111112,'四级');
insert into rec_rela(id, node_id,ancestor_id, broad_id, level)
         VALUES (1711111111111111112,1611111111111111112,1611111111111111111,1211111111111111111,1),
                (1711111111111111113,1611111111111111112,1611111111111111112,1211111111111111111,0);



-- 学生




/**
  写入学生申请表
 */
insert into rec_apply(id,user_id,name,node_id,root_node_id,state)
        VALUES (1811111111111111111,1511111111111111113,'外语能力-四级',1611111111111111112,1611111111111111111,'审核中');
insert into rec_apply(id,user_id,name,node_id,root_node_id,state)
VALUES (1811111111111111112,1511111111111111114,'外语能力-四级',1611111111111111112,1611111111111111111,'审核中');
/**
  写入申请文件
 */
insert into rec_doc(id, name, apply_id, path)
        VALUES (1911111111111111111,'四级证书',1811111111111111111,'计算机与控制工程学院/计算机类/软件工程/student1-学生1号.doc');
insert into rec_doc(id, name, apply_id, path)
VALUES (1911111111111111112,'四级证书',1811111111111111112,'计算机与控制工程学院/计算机类/计算机科学与技术/student2-学生2号.doc');


-- 导员



/**
  给学生项目打分
 */
update rec_apply set course=15,state='已审核' where id=1811111111111111111;
insert into rec_history(id, user_id, course, apply_id, suggestion) values (2111111111111111111,1511111111111111112,15,1811111111111111111,'测试打分');
/**
  导师驳回学生某项
 */
update rec_apply set state='已驳回' ,course=0,reback_reason='测试驳回' where id=1811111111111111112;
insert into rec_history (id, user_id, course, apply_id, suggestion) VALUES (2111111111111111112,1511111111111111112,0,1811111111111111112,'测试驳回');