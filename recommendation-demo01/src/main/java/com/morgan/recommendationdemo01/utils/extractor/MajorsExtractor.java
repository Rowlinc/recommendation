package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.DocForShowDTO;
import com.morgan.recommendationdemo01.POJO.DTO.MajorForShowDTO;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MajorsExtractor implements ResultSetExtractor<List<MajorForShowDTO>> {
    @Override
    public List<MajorForShowDTO> extractData(ResultSet rs) throws SQLException, DataAccessException {
        List<MajorForShowDTO> list = new ArrayList<>();
        while (rs.next()) {
            list.add(MajorForShowDTO.builder()
                    .id(rs.getLong("id"))
                    .name(rs.getString("name"))
                    .broadId(rs.getLong("broad_id")).build());
        }
        return list;
    }
}