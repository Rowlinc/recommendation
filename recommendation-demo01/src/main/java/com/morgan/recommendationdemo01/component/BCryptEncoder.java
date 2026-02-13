package com.morgan.recommendationdemo01.component;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class BCryptEncoder {
    /**
     * 加密Bean,用BCrypt加密
     * @link BCryptPasswordEncoder;
     * Bean有两个实例方法encode(unecryptedPassword)用于加密,matches(unencryptedPassword,encryptedPassword)用于验证
     */
    @Bean
    public PasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
