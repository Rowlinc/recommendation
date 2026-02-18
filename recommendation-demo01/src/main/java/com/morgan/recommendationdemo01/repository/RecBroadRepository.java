package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecBroad;
import com.morgan.recommendationdemo01.POJO.DTO.BroadAndMajors;
import com.morgan.recommendationdemo01.utils.extractor.BroadsAndMajorsExtractor;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecBroadRepository extends CrudRepository<RecBroad,Long> {
    @Query("select * from rec_broad where college_id=:collegeId")
    List<RecBroad> selectByCollegeId (Long collegeId);
    @Query("select * from rec_broad where id=:broadId")
    RecBroad selectByBroadId(Long broadId);
//    @Query(value = """
//            SELECT
//                b.id as broad_id,b.name as broad_name,b.college_id as college_id,
//                u.id as student_id,u.account as student_account,u.name as student_name,
//                u.course as student_course,u.role as student_role,u.stu_major_id as major_id,u.phone as phone
//            FROM rec_broad b LEFT JOIN rec_user_to_broad utb ON b.id = utb.broad_id
//            LEFT JOIN rec_user u ON utb.user_id = u.id AND u.role = 'student'
//            WHERE b.college_id = :#{#collegeId} order by ifnull(u.course,0) desc"""
//            ,resultSetExtractorClass = BroadAndStudentsExtractor.class)
//    List<BroadAndStudents> selectBroadAndStudentsByCollegeId(Long collegeId);

    @Query(value = """
            SELECT
                b.id as broad_id,b.name as broad_name,b.college_id as college_id,
                m.id as major_id,m.name as major_name
            FROM rec_broad b LEFT JOIN rec_major m ON b.id = m.broad_id
            WHERE b.college_id =:collegeId"""
            ,resultSetExtractorClass = BroadsAndMajorsExtractor.class)
    List<BroadAndMajors> selectBroadsAndMajorsByCollegeId(Long collegeId);

//    @Query(value = """
//            SELECT
//                b.id as broad_id,b.name as broad_name,b.college_id as college_id,
//                u.id as student_id,u.account as student_account,u.name as student_name,
//                u.course as student_course,u.role as student_role,u.stu_major_id as major_id,u.phone as phone
//            FROM rec_broad b LEFT JOIN rec_user_to_broad utb ON b.id = utb.broad_id
//            LEFT JOIN rec_user u ON utb.user_id = u.id AND u.role = 'student'
//            WHERE b.id IN (SELECT rutb.broad_id FROM rec_user_to_broad rutb
//            WHERE rutb.user_id = :#{#userId}) order by ifnull(u.course ,0) desc"""
//            ,resultSetExtractorClass = BroadAndStudentsExtractor.class)
//    List<BroadAndStudents> selectBroadAndStudentsByUserId(Long userId);

    @Modifying
    @Query("delete from rec_broad where id=:broadId")
    int deleteBroadById(Long broadId);

    @Query("select b.college_id from rec_broad b join rec_major m on b.id=m.broad_id where m.id=:majorId")
    Long selectCollegeIdByMajorId(Long majorId);

    @Modifying
    @Query("update rec_broad set name=:name where id=:broadId")
    int changeBroadById(Long broadId,String name);

    @Query(value = """
            SELECT
                b.id as broad_id,b.name as broad_name,b.college_id as college_id,
                m.id as major_id,m.name as major_name
            FROM rec_user u join rec_user_to_broad rutb on u.id=rutb.user_id
            join rec_broad b on rutb.broad_id=b.id
            left join rec_major m on b.id=m.broad_id
            where u.id=:userId and u.role='teacher'"""
            ,resultSetExtractorClass = BroadsAndMajorsExtractor.class)
    List<BroadAndMajors> selectBroadsAndMajorsByUserId(Long userId);
}
