package com.morgan.recommendationdemo01.service.impl;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.repository.RecUserRepository;
import com.morgan.recommendationdemo01.service.InitService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 初始化业务类
 * 规定容器开始执行业务前需要进行的初始化操作
 */
@Service
@RequiredArgsConstructor
public class InitServiceImpl implements InitService {
    private final RecUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${super_admin.account}")
    private String superAdminAccount;
    @Value("${super_admin.password}")
    private String superAdminPassword;
    @Value("${super_admin.name}")
    private String superAdminName;

    /**
     * 监听器监听容器就绪之后搜索整张user表,若为空说明第一次创建,添加一个超级管理员账户
     * 账户信息从配置文件获取
     * @note 开启spring事务防止出现问题导致数据不一致
     */
    @Transactional
    @EventListener(ApplicationReadyEvent.class)
    @Override
    public void init(){
        if (userRepository.count()==0){
            userRepository.save(
                    RecUser.builder()
                            .account(superAdminAccount)
                            .password(passwordEncoder.encode(superAdminPassword))
                            .name(superAdminName)
                            .role(RecUser.ROLE_ADMIN)
                            .build()
            );
        }
    }
}
