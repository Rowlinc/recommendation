package com.morgan.recommendationdemo01.service;

import com.morgan.recommendationdemo01.POJO.DTO.StudentResp;

import java.util.List;

public interface CourseService {
//    void finalScore(VerifiedReq verifiedReq);

    void finalScore(List<StudentResp> studentResps);
}

