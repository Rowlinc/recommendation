package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.CollegeAndMajors;
import com.morgan.recommendationdemo01.POJO.DTO.CollegeForShowDTO;
import com.morgan.recommendationdemo01.POJO.DTO.MajorForShowDTO;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 类型映射器
 * 学院与专业一对多
 */
public class CollegeAndMajorsExtractor implements ResultSetExtractor<List<CollegeAndMajors>> {
    @Override
    public List<CollegeAndMajors> extractData(ResultSet rs) throws SQLException, DataAccessException {
        Map<Long,CollegeAndMajors> map=new HashMap<>();
        while(rs.next()){
            Long collegeId=rs.getLong("college_id");
            CollegeAndMajors collegeAndMajors=map.get(collegeId);
            if (collegeAndMajors==null){
                collegeAndMajors=new CollegeAndMajors();
                CollegeForShowDTO college=CollegeForShowDTO.builder()
                        .id(collegeId)
                        .name(rs.getString("college_name")).build();
                collegeAndMajors.setCollege(college);
                map.put(collegeId,collegeAndMajors);
            }
            Long majorId= rs.getLong("major_id");
            if (!rs.wasNull()){
                MajorForShowDTO major= MajorForShowDTO.builder()
                        .id(majorId)
                        .name(rs.getString("major_name"))
                        .broadId(rs.getLong("broad_id")).build();
                collegeAndMajors.getMajors().add(major);
            }
        }
        return new ArrayList<>(map.values());
    }
}
