package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecMajor;
import com.morgan.recommendationdemo01.POJO.DTO.ChangeMajorDTO;
import com.morgan.recommendationdemo01.POJO.DTO.CollegeAndMajors;
import com.morgan.recommendationdemo01.POJO.DTO.MajorForShowDTO;
import com.morgan.recommendationdemo01.utils.extractor.CollegeAndMajorsExtractor;
import com.morgan.recommendationdemo01.utils.extractor.MajorsExtractor;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecMajorRepository extends CrudRepository<RecMajor,Long> {
    @Query("select * from rec_major where id=:#{#majorId}")
    RecMajor selectById(Long majorId);
    @Query(value = """
            select
                c.id as college_id, c.name as college_name,
                m.id as major_id, m.name as major_name, m.broad_id as broad_id
            from rec_college c left join rec_broad b on c.id=b.college_id
            left join rec_major m on b.id=m.broad_id"""
            ,resultSetExtractorClass = CollegeAndMajorsExtractor.class)
    List<CollegeAndMajors> selectAllCollegeAndMajors();
    @Query("select id from rec_major where broad_id=:#{#broadId}")
    List<Long> selectMajorIdsByBroadId(Long broadId);
    @Modifying
    @Query("delete from rec_major where id=:#{#majorId}")
    int deleteMajorById(Long majorId);
    @Query(value = "select id,name,broad_id from rec_major where broad_id=:#{#broadId}",resultSetExtractorClass = MajorsExtractor.class)
    List<MajorForShowDTO> selectMajorsByBroadId(Long broadId);

    @Modifying
    @Query("update rec_major set name=:#{#changeMajorDTO.name} where id=:#{#changeMajorDTO.id}")
    int changeMajorById(ChangeMajorDTO changeMajorDTO);
}
