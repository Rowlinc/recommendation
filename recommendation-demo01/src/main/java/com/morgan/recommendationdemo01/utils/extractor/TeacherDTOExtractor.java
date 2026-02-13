package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.TeacherDTO;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TeacherDTOExtractor implements ResultSetExtractor<List<TeacherDTO>> {
    @Override
    public List<TeacherDTO> extractData(ResultSet rs) throws SQLException, DataAccessException {
        Map<Long,TeacherDTO> map=new HashMap<>();
        while(rs.next()){
            Long teacherId=rs.getLong("teacher_id");
            TeacherDTO teacher=map.get(teacherId);
            if (teacher==null){
                teacher=TeacherDTO.builder()
                        .id(teacherId)
                        .account(rs.getString("teacher_account"))
                        .name(rs.getString("teacher_name"))
                        .role(rs.getString("teacher_role"))
                        .teaAdmCollegeId(rs.getLong("college_id"))
                        .phone(rs.getString("phone")).build();
                map.put(teacherId,teacher);
            }
            Long broadId=rs.getLong("broad_id");
            String broadName=rs.getString("broad_name");
            if(!rs.wasNull()){
                teacher.getBroadIds().add(broadId);
                teacher.getBroadNames().add(broadName);
            }
        }
        return new ArrayList<>(map.values());
    }
}
