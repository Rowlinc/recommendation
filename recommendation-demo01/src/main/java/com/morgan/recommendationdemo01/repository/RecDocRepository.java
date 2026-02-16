package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecDoc;
import com.morgan.recommendationdemo01.POJO.DTO.DocForShowDTO;
import com.morgan.recommendationdemo01.utils.extractor.DocsExtractor;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecDocRepository extends CrudRepository<RecDoc,Long> {
    @Query(value = "select id,apply_id,name,path from rec_doc where apply_id=:#{#applyId}",resultSetExtractorClass = DocsExtractor.class)
    List<DocForShowDTO> selectDocsByApplyId(Long applyId);
    @Modifying
    @Query("delete from rec_doc where apply_id=:#{#applyId}")
    int deleteDocByApplyId(Long applyId);
    @Query("select * from rec_doc where name=:name and apply_id=:applyId")
    RecDoc findDocByNameAndApplyId(String name, Long applyId);
    @Query("select * from rec_doc where id=:docId")
    RecDoc findDocById(Long docId);
    @Modifying
    @Query("delete from rec_doc where id=:docId")
    int deleteDocById(Long docId);

}
