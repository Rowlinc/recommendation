package com.morgan.recommendationdemo01.component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Map;

/**
 * JWT组件进行token操作
 */
@Component
public class JWTComponent {
    // 私钥,自己定义的私钥,32位
    @Value("${jwt.secretKey}")
    private String secretKey;
    private Algorithm algorithm;

    /**
     * 组件初始化方法
     * 初始化加密算法对象。无需反复创建
     */
    @PostConstruct
    private void init() {
        algorithm = Algorithm.HMAC256(secretKey);
    }

    /**
     * token加密方法
     * @param map String类型的键和Object类型的值来定义存进token的变量
     * @return 返回一个字符串类型的token
     */
    public String encode(Map<String, Object> map) {
        // 1天后过期
        LocalDateTime time = LocalDateTime.now().plusDays(1);
        return JWT.create()
                .withPayload(map)
                .withIssuedAt(new Date())
                .withExpiresAt(Date.from(time.atZone(ZoneId.systemDefault()).toInstant()))
                .sign(algorithm);
    }

    /**
     * token解密方法
     * @param token 要解密的token
     * @return 返回值是一个解密后的对象,但不能直接用,只能类内部使用,然后通过{@link #getData}二次解密再暴露
     */
    private DecodedJWT decode(String token) {
        return JWT.require(algorithm).build().verify(token);
    }

    /**
     * 对外暴露的解密方法
     * @param token 要解密的token
     * @param key 要获取的变量的key
     * @return 以Object类型返回要获取的目标变量值,然后在需要的地方自己转换类型
     */
    public Object getData(String token,String key){
        DecodedJWT decodedJWT=decode(token);
        return decodedJWT.getClaim(key).as(Object.class);
    }
}