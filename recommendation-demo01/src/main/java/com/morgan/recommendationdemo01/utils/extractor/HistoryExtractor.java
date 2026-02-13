package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.DTO.HistoryForShowDTO;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HistoryExtractor implements ResultSetExtractor<List<HistoryForShowDTO>> {
    @Override
    public List<HistoryForShowDTO> extractData(ResultSet rs) throws SQLException, DataAccessException {
        List<HistoryForShowDTO> list=new ArrayList<>();
        while (rs.next()){
            list.add(HistoryForShowDTO.builder()
                    .teacherName(rs.getString("teacher_name"))
                    .course(rs.getByte("course"))
                    .suggestion(rs.getString("suggestion"))
                    .scoreTime(rs.getTimestamp("score_time").toLocalDateTime()).build());
        }
        return list;
    }
}
