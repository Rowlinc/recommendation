/**
  获取导员管理的大类
  rutb:ref
  rb:All
 */
explain select rutb.id,rutb.broad_id,rb.name from rec_user_to_broad rutb
                 join rec_broad rb on rb.id=rutb.broad_id
                 where rutb.user_id=1511111111111111112;

/**
  通过大类id获取大类所有提交了申请的学生信息
  rutb:ref
  ru:eq_ref
  ra:ref
 */
explain select ru.id,ru.name,count(ra.id) from rec_user_to_broad rutb
                 join rec_user ru on rutb.user_id=ru.id and ru.role='student'
                 join rec_apply ra on ru.id=ra.user_id
                 where rutb.broad_id=1211111111111111111 group by rutb.user_id;

/**
  点击一个学生时候获取这个学生提交的所有项和材料
  ra:ref
  rd:ref
 */
explain select ra.id,ra.name,ra.course,ra.state,ra.reback_reason,rd.id,rd.name,rd.path from rec_apply ra
                 join rec_doc rd on ra.id=rd.apply_id
                 where ra.user_id=1511111111111111113;


/**
  导师查询某个学生的提交信息和材料
  ra:ref
  rd:ref
 */
explain select ra.name,rd.id,rd.name,rd.path from rec_apply ra
                 join rec_doc rd on ra.id=rd.apply_id
                 where ra.user_id=1511111111111111113;
