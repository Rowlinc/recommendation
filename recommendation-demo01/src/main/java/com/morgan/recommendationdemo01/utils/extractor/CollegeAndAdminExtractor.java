package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.CollegeAdminForShowDTO;
import com.morgan.recommendationdemo01.POJO.DTO.CollegeAndAdmin;
import com.morgan.recommendationdemo01.POJO.DTO.CollegeForShowDTO;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 类型映射器
 * 学院与学院管理员一对多
 */
public class CollegeAndAdminExtractor implements ResultSetExtractor<List<CollegeAndAdmin>> {
    @Override
    public List<CollegeAndAdmin> extractData(ResultSet rs) throws SQLException {
        Map<Long, CollegeAndAdmin> map = new HashMap<>();
        while (rs.next()) {
            Long collegeId = rs.getLong("college_id");
            if (rs.wasNull()) {
                continue; // 跳过无效记录
            }

            // 从Map获取或创建学院对象（去重）
            CollegeAndAdmin collegeAndAdmin = map.get(collegeId);
            if (collegeAndAdmin == null) {
                collegeAndAdmin = new CollegeAndAdmin();
                CollegeForShowDTO college = CollegeForShowDTO.builder()
                        .id(collegeId)
                        .name(rs.getString("college_name"))
                        .build();
                collegeAndAdmin.setCollege(college);
                map.put(collegeId, collegeAndAdmin);
            }

            // 设置管理员信息（如果存在）
            Long adminId = rs.getLong("admin_id");
            if (!rs.wasNull()) {
                CollegeAdminForShowDTO admin = CollegeAdminForShowDTO.builder()
                        .id(adminId)
                        .account(rs.getString("admin_account"))
                        .name(rs.getString("admin_name"))
                        .role(rs.getString("admin_role"))
                        .phone(rs.getString("phone"))
                        .teaAdmCollegeId(collegeId)
                        .build();
                collegeAndAdmin.getCollegeAdmins().add(admin);
            }
        }
        return new ArrayList<>(map.values());
    }
}