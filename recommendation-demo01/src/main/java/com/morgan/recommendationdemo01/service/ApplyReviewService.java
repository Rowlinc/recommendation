package com.morgan.recommendationdemo01.service;

import com.morgan.recommendationdemo01.POJO.DTO.*;

import java.util.List;

public interface ApplyReviewService {
    Long selectBroadIdByApplyId(Long applyId);

    void changeApplyCourse(ApplyScoreDTO applyScoreDTO,Long teacherId);

    ApplyForShowDTO insertApply(Long userId,Long nodeId);

    void insertDoc(InsertDocDTO insertDocDTO);

    Long selectUserIdByApplyId(Long applyId);

    List<HistoryForShowDTO> selectHistoryByApplyId(Long applyId);

    List<DocForShowDTO> selectDocsByApplyId(Long applyId);

    void deleteApply(Long applyId);
}
