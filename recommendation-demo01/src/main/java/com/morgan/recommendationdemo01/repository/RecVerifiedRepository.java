package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecVerified;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecVerifiedRepository extends CrudRepository<RecVerified,Long> {

    @Modifying
    @Query("insert ignore into rec_verified (id, score, ranking, comment,verified) values (:#{#verified.id},:#{#verified.score},:#{#verified.ranking},:#{#verified.comment},:#{#verified.verified})")
    int insert(RecVerified verified);

    @Query("select * from rec_verified where id=:userId")
    RecVerified selectById(Long userId);

//    @Query("select * from rec_verified where verified=1")
//    List<RecVerified> findSameMajorVerifiedStudents(Long studentId);

    @Modifying
    @Query("update rec_verified set score=0, ranking=0,comment=null,verified=0 where id=:studentId")
    void toUnverified(Long studentId);
}
