package com.morgan.recommendationdemo01.service.impl;

import com.morgan.recommendationdemo01.POJO.DO.RecVerified;
import com.morgan.recommendationdemo01.POJO.DO.RecVerifiedHistory;
import com.morgan.recommendationdemo01.POJO.DTO.StudentResp;
import com.morgan.recommendationdemo01.repository.RecVerifiedHistoryRepository;
import com.morgan.recommendationdemo01.repository.RecVerifiedRepository;
import com.morgan.recommendationdemo01.service.CourseService;
import com.morgan.recommendationdemo01.utils.UserIdHolder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 成绩管理服务
 * 负责管理所有的成绩的相关操作
 */
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final RecVerifiedRepository verifiedRepository;
    private final RecVerifiedHistoryRepository verifiedHistoryRepository;
//    /**
//     * 终审打分
//     * @param verifiedReq
//     * @note 到底应该怎么排序
//     */
//    @Override
//    public void finalScore(VerifiedReq verifiedReq) {
//        List<RecVerified> allVerifiedStudents = verifiedRepository.findSameMajorVerifiedStudents(verifiedReq.getId());
//        allVerifiedStudents.add(RecVerified.builder()
//                .id(verifiedReq.getId())
//                .score(verifiedReq.getScore())
//                .ranking(0)
//                .comment(verifiedReq.getComment())
//                .verified(1)
//                .build());
//        //重新进行降序排序,重新排名
//        allVerifiedStudents.sort(Comparator.comparing(RecVerified::getScore).reversed());
//        for(int i=1;i<=allVerifiedStudents.size();i++){
//            allVerifiedStudents.get(i-1).setRanking(i);
//        }
//        verifiedRepository.saveAll(allVerifiedStudents);
//    }

    @Transactional
    @Override
    public void finalScore(List<StudentResp> studentResps) {
        List<RecVerified> verifieds=new ArrayList<>();
        StudentResp studentResp;
        for (int i=1;i<=studentResps.size();i++){
            studentResp=studentResps.get(i-1);
            if(studentResp.getAccount()==null){
                verifiedHistoryRepository.save(RecVerifiedHistory.builder()
                        .userId(UserIdHolder.getUserId())
                        .studentId(studentResp.getId())
                        .score(studentResp.getScore())
                        .comment(studentResp.getComment()).build());
            }
            verifieds.add(RecVerified.builder()
                    .id(studentResp.getId())
                    .score(studentResp.getScore())
                    .ranking(i)
                    .comment(studentResp.getComment())
                    .verified(studentResp.getVerified()).build());
        }
        verifiedRepository.saveAll(verifieds);
    }
}
