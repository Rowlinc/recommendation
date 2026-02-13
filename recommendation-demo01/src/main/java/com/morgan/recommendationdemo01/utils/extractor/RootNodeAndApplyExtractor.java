package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.ApplyForShowDTO;
import com.morgan.recommendationdemo01.POJO.DTO.RootNodeDTO;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RootNodeAndApplyExtractor implements ResultSetExtractor<List<RootNodeDTO>> {
    @Override
    public List<RootNodeDTO> extractData(ResultSet rs) throws SQLException, DataAccessException {
        Map<Long,RootNodeDTO> map=new HashMap<>();
        while (rs.next()){
            Long rootNodeId= rs.getLong("root_node_id");
            RootNodeDTO rootNodeDTO=map.get(rootNodeId);
            if (rootNodeDTO==null){
                rootNodeDTO=RootNodeDTO.builder()
                        .rootNodeId(rootNodeId)
                        .rootNodeName(rs.getString("root_node_name")).build();
                map.put(rootNodeId,rootNodeDTO);
            }
            Long applyId=rs.getLong("apply_id");
            if (!rs.wasNull()){
                ApplyForShowDTO apply=ApplyForShowDTO.builder()
                        .id(applyId)
                        .name(rs.getString("apply_name"))
                        .userId(rs.getLong("user_id"))
                        .rootNodeId(rs.getLong("root_node_id"))
                        .nodeId(rs.getLong("node_id"))
                        .course(rs.getByte("apply_course"))
                        .status(rs.getString("apply_status"))
                        .rejectReason(rs.getString("reject_reason")).build();
                if (apply.getRejectReason()==null)apply.setRejectReason("");
                rootNodeDTO.getApply().add(apply);
            }
        }
        return new ArrayList<>(map.values());
    }
}
