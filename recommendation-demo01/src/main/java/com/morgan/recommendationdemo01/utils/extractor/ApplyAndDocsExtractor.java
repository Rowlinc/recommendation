package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.ApplyAndDocs;
import com.morgan.recommendationdemo01.POJO.DTO.ApplyForShowDTO;
import com.morgan.recommendationdemo01.POJO.DTO.DocForShowDTO;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ApplyAndDocsExtractor implements ResultSetExtractor<ApplyAndDocs> {
    @Override
    public ApplyAndDocs extractData(ResultSet rs) throws SQLException {
        ApplyAndDocs applyAndDocs=null;
        while(rs.next()){
            Long applyId=rs.getLong("apply_id");
            if(applyAndDocs==null){
                applyAndDocs=new ApplyAndDocs();
                applyAndDocs.setApply(ApplyForShowDTO.builder()
                        .id(applyId)
                        .userId(rs.getLong("user_id"))
                        .nodeId(rs.getLong("node_id"))
                        .rootNodeId(rs.getLong("root_node_id"))
                        .name(rs.getString("apply_name"))
                        .course(rs.getByte("apply_course"))
                        .status(rs.getString("apply_status"))
                        .rejectReason(rs.getString("apply_reject_reason"))
                        .build());
                applyAndDocs.setDocs(new ArrayList<>());
            }
            Long docId=rs.getLong("doc_id");
            if(!rs.wasNull()){
                applyAndDocs.getDocs().add(DocForShowDTO.builder()
                        .id(docId)
                        .name(rs.getString("doc_name"))
                        .path(rs.getString("doc_path"))
                        .applyId(applyId).build());
            }
        }
        return applyAndDocs;
    }
}
