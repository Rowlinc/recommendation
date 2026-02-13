package com.morgan.recommendationdemo01.service.impl;

import com.morgan.recommendationdemo01.POJO.DTO.InsertCollegeAdminDTO;
import com.morgan.recommendationdemo01.service.UserManagerService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
class UserManagerServiceImplTest {
    @Autowired
    private UserManagerService userManagerService;

//    @Test
//    void updateUserPassword() {
//        userManagerService.updateUserPassword("testNewPassword",1421119407812464640L);
//    }
//
//    @Test
//    void selectByAccount() {
//        log.debug("\n\n得到用户: {}",userManagerService.selectByAccount("college_account"));
//    }

    @Test
    void resetUserPassword() {
        userManagerService.resetUserPassword(1421119407812464640L);
    }

    @Test
    void insertCollegeAdmin() {
        userManagerService.insertCollegeAdmin(
                InsertCollegeAdminDTO.builder()
                        .account("college_account")
                        .password("college_account")
                        .name("学院管理员1号")
                        .phone("19503860207")
                        .teaAdmCollegeId(1420975532120690688L).build()
        );
    }

    @Test
    void changeCollegeAdmin() {
        userManagerService.changeCollegeAdmin(
                InsertCollegeAdminDTO.builder()
                        .account("college_account2")
                        .password("college_account2")
                        .name("学院管理员2号")
                        .phone("15631573705")
                        .teaAdmCollegeId(1420975532120690688L)
                        .build()
        );
    }

    @Test
    void insertTeacher() {
    }

    @Test
    void insertStudent() {
    }
}