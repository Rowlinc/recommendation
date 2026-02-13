package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.TeacherForShowDTO;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TeacherForShowDTOExtractor implements ResultSetExtractor<List<TeacherForShowDTO>> {
    @Override
    public List<TeacherForShowDTO> extractData(ResultSet rs) throws SQLException, DataAccessException {
        Map<Long,TeacherForShowDTO> map=new HashMap<>();
        while (rs.next()){
            Long teacherId=rs.getLong("teacher_id");
            TeacherForShowDTO teacher=map.get(teacherId);
            if (teacher==null){
                teacher=TeacherForShowDTO.builder()
                        .id(teacherId)
                        .account(rs.getString("teacher_account"))
                        .name(rs.getString("teacher_name"))
                        .role(rs.getString("teacher_role"))
                        .teaAdmCollegeId(rs.getLong("college_id"))
                        .phone(rs.getString("phone")).build();
                map.put(teacherId,teacher);
            }
            Long broadId=rs.getLong("broad_id");
            if (!rs.wasNull()){
                teacher.getBroadIds().add(broadId);
            }
        }
        return new ArrayList<>(map.values());
    }
}
