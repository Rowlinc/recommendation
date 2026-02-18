package com.morgan.recommendationdemo01.service.impl;

import com.morgan.recommendationdemo01.POJO.DO.RecVerified;
import com.morgan.recommendationdemo01.POJO.DTO.VerifiedReq;
import com.morgan.recommendationdemo01.repository.RecVerifiedRepository;
import com.morgan.recommendationdemo01.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

/**
 * 成绩管理服务
 * 负责管理所有的成绩的相关操作
 */
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final RecVerifiedRepository verifiedRepository;
    /**
     * 终审打分
     * @param verifiedReq
     * @note 到底应该怎么排序
     */
    @Override
    public void finalScore(VerifiedReq verifiedReq) {
        List<RecVerified> allVerifiedStudents = verifiedRepository.findSameMajorVerifiedStudents(verifiedReq.getId());
        allVerifiedStudents.add(RecVerified.builder()
                .id(verifiedReq.getId())
                .score(verifiedReq.getScore())
                .ranking(0)
                .comment(verifiedReq.getComment())
                .verified(1)
                .build());
        //重新进行降序排序,重新排名
        allVerifiedStudents.sort(Comparator.comparing(RecVerified::getScore).reversed());
        for(int i=1;i<=allVerifiedStudents.size();i++){
            allVerifiedStudents.get(i-1).setRanking(i);
        }
        verifiedRepository.saveAll(allVerifiedStudents);
    }
}
