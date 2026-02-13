package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecHistory;
import com.morgan.recommendationdemo01.POJO.DTO.HistoryForShowDTO;
import com.morgan.recommendationdemo01.utils.extractor.HistoryExtractor;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecHistoryRepository extends CrudRepository<RecHistory,Long> {
    @Query(value = """
           select
               u.name as teacher_name, h.course as course, h.suggestion as suggestion,
               h.create_time as score_time
           from rec_history h join rec_user u on h.user_id=u.id 
           where h.apply_id=:#{#applyId} order by h.create_time desc"""
           , resultSetExtractorClass = HistoryExtractor.class)
    List<HistoryForShowDTO> selectScoreHistoryByApplyId(Long applyId);
}
