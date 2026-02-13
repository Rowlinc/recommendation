package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecCountRule;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecCountRuleRepository extends CrudRepository<RecCountRule,Long> {
    @Query("select * from rec_count_rule where broad_id=:#{#broadId}")
    List<RecCountRule> selectByBroadId(Long broadId);
    @Modifying
    @Query("delete from rec_count_rule where broad_id=:#{#broadId}")
    int deleteRulesByBroadId(Long broadId);
}
