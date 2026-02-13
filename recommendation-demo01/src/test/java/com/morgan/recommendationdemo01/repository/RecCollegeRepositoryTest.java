package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecCollege;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest
class RecCollegeRepositoryTest {

    @Autowired
    private RecCollegeRepository collegeRepository;

    @Test
    void insertCollege() {
        log.debug("影响条数: {}",collegeRepository.save(RecCollege.builder().name("外语学院").build()));
    }



}