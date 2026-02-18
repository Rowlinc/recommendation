package com.morgan.recommendationdemo01.service;

import com.morgan.recommendationdemo01.POJO.DO.RecDoc;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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

    void addDoc(Long applyId, MultipartFile file) throws IOException;

    void deleteDocById(Long docId) throws IOException;

    boolean isReviewed(Long applyId);

    RecDoc existDoc(Long docId);

    void openDoc(RecDoc doc, HttpServletResponse response) throws IOException;

    ApplyAndDocs selectApplyAndDocsByNodeIdAndUserId(Long nodeId,Long userId);

    void toReviewing(Long applyId);

    void toUnverified(Long studentId);
}
