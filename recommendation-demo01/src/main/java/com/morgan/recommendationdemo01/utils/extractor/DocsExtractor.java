package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.DocForShowDTO;
import com.morgan.recommendationdemo01.POJO.DTO.HistoryForShowDTO;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DocsExtractor implements ResultSetExtractor<List<DocForShowDTO>> {
    @Override
    public List<DocForShowDTO> extractData(ResultSet rs) throws SQLException, DataAccessException {
        List<DocForShowDTO> list = new ArrayList<>();
        while (rs.next()) {
            list.add(DocForShowDTO.builder()
                    .id(rs.getLong("id"))
                    .applyId(rs.getLong("apply_id"))
                    .name(rs.getString("name"))
                    .path(rs.getString("path")).build());
        }
        return list;
    }
}
