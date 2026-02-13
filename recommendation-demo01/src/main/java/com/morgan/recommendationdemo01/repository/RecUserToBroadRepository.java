package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecUserToBroad;
import com.morgan.recommendationdemo01.POJO.DTO.DeleteTeacherInBroadDTO;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecUserToBroadRepository extends CrudRepository<RecUserToBroad,Long> {
    @Modifying
    @Query("delete from rec_user_to_broad where user_id=:#{#userId}")
    int deleteUserToBroadByUserId(Long userId);
    @Query("select broad_id from rec_user_to_broad where user_id=:#{#userId}")
    List<Long> selectUserToBroadByUserId(Long userId);
    @Query("select b.name from rec_broad b join rec_user_to_broad rutb on b.id=rutb.broad_id where rutb.user_id=:#{#userId}")
    List<String> selectBroadNamesByUserId(Long userId);
    @Query("select user_id from rec_user_to_broad where broad_id=:#{#broadId}")
    List<Long> selectUserIdsByBroadId(Long broadId);
    @Modifying
    @Query("delete from rec_user_to_broad where user_id=:#{#deleteTeacherInBroadDTO.teacherId} and broad_id=:#{#deleteTeacherInBroadDTO.broadId}")
    int deleteUserToBroadByUserIdAndBroadId(DeleteTeacherInBroadDTO deleteTeacherInBroadDTO);
}
