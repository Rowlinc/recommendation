package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.*;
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
 * 申请和材料文件一对多
 */
public class AppAndDocsExtractor implements ResultSetExtractor<List<AppAndDocs>> {
    @Override
    public List<AppAndDocs> extractData(ResultSet rs) throws SQLException, DataAccessException {
        Map<Long, AppAndDocs> map = new HashMap<>();
        while (rs.next()) {
            Long applyId = rs.getLong("apply_id");
            AppAndDocs appAndDocs = map.get(applyId);
            if (appAndDocs == null) {
                appAndDocs = new AppAndDocs();
                ApplyForShowDTO applyForShowDTO = ApplyForShowDTO.builder()
                        .id(applyId)
                        .userId(rs.getLong("student_id"))
                        .name(rs.getString("node_full_name"))
                        .nodeId(rs.getLong("node_id"))
                        .rootNodeId(rs.getLong("root_node_id"))
                        .course(rs.getByte("apply_course"))
                        .status(rs.getString("apply_status"))
                        .rejectReason(rs.getString("reject_reason")).build();
                appAndDocs.setApply(applyForShowDTO);
                map.put(applyId, appAndDocs);
            }
            if (!rs.wasNull()){
                DocForShowDTO docForShowDTO = DocForShowDTO.builder()
                        .id(rs.getLong("doc_id"))
                        .name(rs.getString("doc_full_name"))
                        .applyId(applyId)
                        .path(rs.getString("doc_save_path")).build();
                appAndDocs.getDocs().add(docForShowDTO);
            }
        }
        return new ArrayList<>(map.values());
    }
}
