package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecVerifiedHistory;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecVerifiedHistoryRepository extends CrudRepository<RecVerifiedHistory,Long> {
}
