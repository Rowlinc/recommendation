package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.BroadAndMajors;
import com.morgan.recommendationdemo01.POJO.DTO.BroadForShowDTO;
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
 * 大类和专业一对多映射
 */
public class BroadsAndMajorsExtractor implements ResultSetExtractor<List<BroadAndMajors>> {
    @Override
    public List<BroadAndMajors> extractData(ResultSet rs) throws DataAccessException, SQLException {
        Map<Long,BroadAndMajors> map=new HashMap<>();
        while(rs.next()){
            Long broadId=rs.getLong("broad_id");
            BroadAndMajors broadAndMajors =map.get(broadId);
            if (broadAndMajors ==null){
                broadAndMajors =new BroadAndMajors();
                BroadForShowDTO broad=BroadForShowDTO.builder()
                        .id(broadId)
                        .name(rs.getString("broad_name"))
                        .collegeId(rs.getLong("college_id")).build();
                broadAndMajors.setBroad(broad);
                map.put(broadId, broadAndMajors);
            }
            //因为数据库返回值可能是右侧为空,所有先判断本条数据是否存在专业
            Long majorId =rs.getLong("major_id");
            if (!rs.wasNull()){
                MajorForShowDTO major=MajorForShowDTO.builder()
                        .id(majorId)
                        .name(rs.getString("major_name"))
                        .broadId(broadId).build();
                broadAndMajors.getMajors().add(major);
            }
        }
        return new ArrayList<>(map.values());
    }
}
