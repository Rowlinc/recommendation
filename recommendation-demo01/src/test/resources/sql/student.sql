/**
  根据学生所在大类的id获取一级指标点
  rutb:ref
  rr:ref
  rn:eq_ref
 */
explain select distinct rn.id,rn.name,rr.max_count,rr.max_course from rec_user_to_broad rutb
                join rec_rela rr on rutb.broad_id=rr.broad_id and rr.ancestor_id is null
                join rec_node rn on rr.node_id=rn.id
                where rutb.broad_id=1211111111111111111;
/**
  根据一级指标点id和学院id获取指标点所有子孙指标点
  rr:ref
  rr1:ref
  rn:eq_ref
  rn1:eq_ref
 */
explain select rr.id as node_id,rr.level as node_level,rn.name as node_name,rr1.id as parent_id,rn1.name as parent_name from rec_rela rr
                 join rec_rela rr1 on rr.ancestor_id=rr1.ancestor_id and rr1.level=rr.level-1
                 join rec_node rn on rr.node_id=rn.id
                 join rec_node rn1 on rr1.node_id=rn1.id
                 where rr.broad_id=1211111111111111111 and rr.ancestor_id=1611111111111111111;
/**
  根据一级指标点id和学生id获取学生一级指标点下提交的所有项
  rec_apply:ref
 */
explain select id as apply_id,node_id,state,course,reback_reason from rec_apply
                 where root_node_id=1611111111111111111 and user_id=1511111111111111113;
/**
  查询某一项的完整路径
  rr:ref
  rn:eq_ref
 */
explain select GROUP_CONCAT(rn.name order by rr.level desc separator '-') from rec_rela rr
                 join rec_node rn on rr.ancestor_id=rn.id
                 where rr.node_id=1611111111111111112;
/**
  学生查看当前提交项(id已获取)的所有提交文件
  rec_doc:ref
 */
explain select id,name,path from rec_doc where apply_id=1811111111111111111;
/**
  学生查看某一项的打分记录
  rec_history:ref
 */
explain select * from rec_history where apply_id=1811111111111111111 order by update_time desc ;
/**
  生成学生的个人上传路径
  ru/rm/rb/rc:const
 */
explain select concat_ws('/',rc.name,rb.name,rm.name,concat(ru.account,'-',ru.name)) from rec_user ru
                              join rec_major rm on ru.stu_major_id=rm.id
                              join rec_broad rb on rm.broad_id=rb.id
                              join rec_college rc on rb.college_id=rc.id
                              where (ru.role='student' and ru.id=1511111111111111113);
/**
  生成学生文件全名称(用于展示,表中只存文件名)
  rd/ra:const
 */
explain select concat(ra.name,'-',rd.name) from rec_doc rd
                        join rec_apply ra on rd.apply_id=ra.id
                        where rd.id=1911111111111111111;

/**
  生成当前总成绩
  rec_apply:ref
 */
explain select
            sum(case when state='已审核' then course else 0 end )
            from rec_apply where user_id=1511111111111111113;

explain select c.*,m.* from rec_college c join rec_broad b on c.id=b.college_id
            join rec_major m on b.id=m.broad_id;

select n.id,n.name,n.broad_id,n.max_count,n.max_course,n.description,r.ancestor_id from rec_rela r join rec_node n on r.node_id=n.id where n.broad_id=1423289839193903104 and (r.level=1 or r.level is null)