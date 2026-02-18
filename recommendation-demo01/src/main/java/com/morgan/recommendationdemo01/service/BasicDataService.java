package com.morgan.recommendationdemo01.service;

import com.morgan.recommendationdemo01.POJO.DTO.*;

import java.util.List;

public interface BasicDataService {
    void insertCollege(String name);

    List<CollegeAndAdmin> selectAllCollegeAndAdmin();

    void deleteCollegeById(Long collegeId);

    void changeCollegeById(Long college,String name);

    void changeBroadById( Long broadId,String name);

    void changeMajorById(Long majorId,String name);

    List<CollegeAndMajors> selectAllCollegeAndMajors();

    void insertBroad(Long collegeId,String name);

    void insertMajor(Long broadId,String name);

    BroadForShowDTO selectBroadByBroadId(Long broadId);

    void deleteBroad(Long broadId);

    Long selectCollegeIdByMajorId(Long majorId);

    void deleteMajor(Long majorId);

//    List<MajorForShowDTO> selectMajorsByBroadId(Long broadId);

    List<BroadAndMajors> selectBroadsAndMajorsByUserId(Long userId);

    Long selectBroadIdByMajorId(Long majorId);
}
