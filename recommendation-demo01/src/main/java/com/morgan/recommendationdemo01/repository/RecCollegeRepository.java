package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecCollege;
import com.morgan.recommendationdemo01.POJO.DTO.CollegeAndAdmin;
import com.morgan.recommendationdemo01.utils.extractor.CollegeAndAdminExtractor;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecCollegeRepository extends CrudRepository<RecCollege,Long> {
    @Query(value = """
            select
                c.id as college_id, c.name as college_name, u.id as admin_id, u.account as admin_account,
                u.name as admin_name, u.role as admin_role, u.phone as phone
                from rec_college c left join rec_user u on c.id=u.tea_adm_college_id and u.role='college_admin'"""
            ,resultSetExtractorClass = CollegeAndAdminExtractor.class)
    List<CollegeAndAdmin> selectAllCollegeAndAdmin();
    @Modifying
    @Query("delete from rec_college where id=:#{#collegeId}")
    int deleteCollegeById(Long collegeId);
    @Modifying
    @Query("update rec_college set name=:#{#college.name} where id=:#{#college.id}")
    int changeCollegeById(RecCollege college);
    @Query("select * from rec_college where id=:#{#collegeId}")
    RecCollege selectById(Long collegeId);
}
