package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
@Slf4j
class RecUserRepositoryTest {
    @Autowired
    private RecUserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void selectById(){
        RecUser recUser=userRepository.findById(1421006018553532416L).get();
        boolean result=passwordEncoder.matches("super_admin",recUser.getPassword());
        System.out.println("\n\n\n\n\n");
        log.debug("结果为:{}",result);
    }

    @Test
    void deleteUserById() {
//        userRepository.deleteUserById();
    }
}