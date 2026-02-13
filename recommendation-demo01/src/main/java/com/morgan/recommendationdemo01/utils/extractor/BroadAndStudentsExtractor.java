package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.BroadAndStudents;
import com.morgan.recommendationdemo01.POJO.DTO.BroadForShowDTO;
import com.morgan.recommendationdemo01.POJO.DTO.StudentForShowDTO;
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
 * 大类和学生一对多映射
 */
public class BroadAndStudentsExtractor implements ResultSetExtractor<List<BroadAndStudents>> {
    @Override
    public List<BroadAndStudents> extractData(ResultSet rs) throws DataAccessException, SQLException {
        Map<Long,BroadAndStudents> map=new HashMap<>();
        while(rs.next()){
            Long broadId=rs.getLong("broad_id");
            BroadAndStudents broadAndStudents=map.get(broadId);
            if (broadAndStudents==null){
                broadAndStudents=new BroadAndStudents();
                BroadForShowDTO broad=BroadForShowDTO.builder()
                        .id(broadId)
                        .name(rs.getString("broad_name"))
                        .collegeId(rs.getLong("college_id")).build();
                broadAndStudents.setBroad(broad);
                map.put(broadId,broadAndStudents);
            }
            //因为数据库返回值可能是右侧为空,所有先判断本条数据是否存在学生
            Long userId=rs.getLong("student_id");
            if (!rs.wasNull()){
                StudentForShowDTO student=StudentForShowDTO.builder()
                        .id(userId)
                        .account(rs.getString("student_account"))
                        .name(rs.getString("student_name"))
                        .course(rs.getBigDecimal("student_course"))
                        .role(rs.getString("student_role"))
                        .stuMajorId(rs.getLong("major_id"))
                        .phone(rs.getString("phone"))
                        .broadId(broadId).build();
                broadAndStudents.getStudents().add(student);
            }
        }
        return new ArrayList<>(map.values());
    }
}
