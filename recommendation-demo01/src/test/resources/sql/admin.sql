/**
  管理员获取学院所有类别
  ru:const
  rb:ref
 */
explain select rb.id,rb.name from rec_broad rb
                 join rec_user ru on ru.tea_adm_college_id=rb.college_id
                 where ru.account='admin1' and ru.role='admin';
explain select b.*,su.* from rec_broad b left join (select * from rec_user_to_broad utb join rec_user u on utb.user_id=u.id where u.role='student') as su on b.id=su.broad_id where b.college_id=1420975532120690688;
SELECT
    b.id,b.name,college_id,
    u.id,u.account,u.name,u.course,u.role,u.stu_major_id,u.phone
FROM rec_broad b LEFT JOIN (SELECT utb.*FROM rec_user_to_broad utb JOIN rec_user u ON utb.user_id = u.id WHERE u.role = 'student') AS student_utb ON b.id = student_utb.broad_id
LEFT JOIN rec_user u ON student_utb.user_id = u.id WHERE b.college_id = 1420975532120690688;

select * from rec_user where account="computer_teacher"