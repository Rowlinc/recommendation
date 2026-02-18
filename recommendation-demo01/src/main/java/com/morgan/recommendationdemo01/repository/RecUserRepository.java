package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DTO.ChangeTeacherDTO;
import com.morgan.recommendationdemo01.POJO.DTO.StudentResp;
import com.morgan.recommendationdemo01.POJO.DTO.TeacherDTO;
import com.morgan.recommendationdemo01.utils.extractor.TeacherDTOExtractor;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecUserRepository extends CrudRepository<RecUser,Long> {
    @Modifying
    @Query("delete from rec_user where id=:userId")
    int deleteUserById(Long userId);
    @Modifying
    @Query("update rec_user set password=:password where id=:userId")
    int changeUserPasswordById(Long userId, String password);
    @Query("select * from rec_user where account=:account")
    RecUser selectByAccount(String account);
    @Query("select * from rec_user where tea_adm_college_id=:#{#user.teaAdmCollegeId} and role=:#{#user.role}")
    RecUser selectByCollegeIdAndRole(RecUser user);
    @Query("select * from rec_user where id=:userId")
    RecUser selectById(Long userId);
//    @Query(value = """
//            select
//                u.id as teacher_id, u.account as teacher_account, u.name as teacher_name, u.role as teacher_role,
//                u.tea_adm_college_id as college_id, u.phone as phone,utb.broad_id as broad_id
//            from rec_user u join rec_user_to_broad utb on u.id=utb.user_id and u.role='teacher'
//            where u.tea_adm_college_id=:#{#collegeId}"""
//            ,resultSetExtractorClass = TeacherForShowDTOExtractor.class)
//    List<TeacherForShowDTO> selectAllTeacherByCollegeId(Long collegeId);

    @Query(value = """
            select
                u.id as teacher_id, u.account as teacher_account, u.name as teacher_name, u.role as teacher_role,
                u.tea_adm_college_id as college_id, u.phone as phone, b.name as broad_name,b.id as broad_id
            from rec_user u join rec_user_to_broad as rutb on u.id=rutb.user_id and u.role='teacher'
            join rec_broad b on rutb.broad_id=b.id
            where rutb.broad_id=:broadId"""
            , resultSetExtractorClass = TeacherDTOExtractor.class)
    List<TeacherDTO> selectTeachersByBroadId(Long broadId);

//    @Query(value = """
//            select
//                u.id as teacher_id, u.account as teacher_account, u.name as teacher_name, u.role as teacher_role,
//                u.tea_adm_college_id as college_id, u.phone as phone, b.name as broad_name,b.id as broad_id
//            from rec_user u left join rec_user_to_broad rutb on u.id=rutb.user_id
//            left join rec_broad b on rutb.broad_id=b.id
//            where u.tea_adm_college_id=:#{#collegeId} and u.role='teacher'"""
//            , resultSetExtractorClass = TeacherDTOExtractor.class)
//    List<TeacherDTO> selectAllTeachersByCollegeId(Long collegeId);

    @Modifying
    @Query("update rec_user set name=:#{#changeTeacherDTO.name},account=:#{#changeTeacherDTO.account},phone=:#{#changeTeacherDTO.phone} where id=:#{#changeTeacherDTO.id}")
    int changeTeacher(ChangeTeacherDTO changeTeacherDTO);

//    @Query("""
//             select u.id as id, u.account as account,u.name as name,u.course as course,u.phone as phone,
//                    v.verified as verified,v.score as score,v.ranking as ranking,v.comment as comment
//             from rec_user_to_broad rutb join rec_user u on rutb.user_id=u.id
//             join rec_verified v on u.id=v.id
//             where rutb.broad_id=:broadId
//             """)
//    List<StudentResp> selectStudentsByBroadId(Long broadId);

    @Query("""
             select u.id as id, u.account as account,u.name as name,u.course as course,u.phone as phone,
                    v.verified as verified,v.score as score,v.ranking as ranking,v.comment as comment
             from rec_user u
             join rec_verified v on u.id=v.id
             where u.stu_major_id=:majorId and u.role='student'
             """)
    List<StudentResp> selectStudentsByMajorId(Long majorId);

    @Query("""
             select u.id as id, u.account as account,u.name as name,u.course as course,u.phone as phone,
                    v.verified as verified,v.score as score,v.ranking as ranking,v.comment as comment
             from rec_user u
             join rec_verified v on u.id=v.id
             where u.id=:studentId
             """)
    StudentResp selectStudentByStudentId(Long studentId);
}
