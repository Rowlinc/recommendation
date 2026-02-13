package com.morgan.recommendationdemo01.service;

import com.morgan.recommendationdemo01.POJO.DTO.*;

import java.util.List;

public interface BasicDataService {
    CollegeForShowDTO insertCollege(InsertCollegeDTO insertCollegeDTO);

    List<CollegeAndAdmin> selectAllCollegeAndAdmin();

    void deleteCollegeById(Long collegeId);

    CollegeForShowDTO changeCollegeById(CollegeForShowDTO collegeForShowDTO);

    void changeBroadById( ChangeBroadDTO changeBroadDTO);

    void changeMajorById( ChangeMajorDTO changeMajorDTO);

    List<CollegeAndMajors> selectAllCollegeAndMajors();

    BroadForShowDTO insertBroad(InsertBroadDTO insertBroadDTO);

    MajorForShowDTO insertMajor(InsertMajorDTO insertMajorDTO);

    BroadForShowDTO selectBroadByBroadId(Long broadId);

    void deleteBroad(Long broadId);

    Long selectCollegeIdByMajorId(Long majorId);

    void deleteMajor(Long majorId);

    List<MajorForShowDTO> selectMajorsByBroadId(Long broadId);
}
