package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecNode;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecNodeRepository extends CrudRepository<RecNode,Long> {
    @Query("select b.college_id from rec_node n join rec_broad b on n.broad_id=b.id where n.id=:#{#nodeId}")
    Long selectCollegeIdById(Long nodeId);
    @Modifying
    @Query("delete from rec_node where id=:#{#nodeId}")
    int deleteNodeById(Long nodeId);
    @Query("select broad_id from rec_node where id=:#{#nodeId}")
    Long selectBroadIdById(Long nodeId);
    @Query("select * from rec_node where id=:nodeId")
    RecNode selectNodeById(Long nodeId);
}
