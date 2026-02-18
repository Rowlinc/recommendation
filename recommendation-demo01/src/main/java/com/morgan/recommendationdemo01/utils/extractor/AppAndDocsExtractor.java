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
public class AppAndDocsExtractor implements ResultSetExtractor<List<ApplyAndDocs>> {
    @Override
    public List<ApplyAndDocs> extractData(ResultSet rs) throws SQLException, DataAccessException {
        Map<Long, ApplyAndDocs> map = new HashMap<>();
        while (rs.next()) {
            Long applyId = rs.getLong("apply_id");
            ApplyAndDocs applyAndDocs = map.get(applyId);
            if (applyAndDocs == null) {
                applyAndDocs = new ApplyAndDocs();
                ApplyForShowDTO applyForShowDTO = ApplyForShowDTO.builder()
                        .id(applyId)
                        .userId(rs.getLong("student_id"))
                        .name(rs.getString("node_full_name"))
                        .nodeId(rs.getLong("node_id"))
                        .rootNodeId(rs.getLong("root_node_id"))
                        .course(rs.getByte("apply_course"))
                        .status(rs.getString("apply_status"))
                        .rejectReason(rs.getString("reject_reason")).build();
                applyAndDocs.setApply(applyForShowDTO);
                map.put(applyId, applyAndDocs);
            }
            Long docId= rs.getLong("doc_id");
            if (!rs.wasNull()){
                DocForShowDTO docForShowDTO = DocForShowDTO.builder()
                        .id(docId)
                        .name(rs.getString("doc_full_name"))
                        .applyId(applyId)
                        .path(rs.getString("doc_save_path")).build();
                applyAndDocs.getDocs().add(docForShowDTO);
            }
        }
        return new ArrayList<>(map.values());
    }
}
