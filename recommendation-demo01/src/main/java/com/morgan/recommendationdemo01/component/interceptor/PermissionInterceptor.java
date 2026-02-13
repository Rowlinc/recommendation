package com.morgan.recommendationdemo01.component.interceptor;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.component.JWTComponent;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.utils.UserIdHolder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import java.util.HashMap;
import java.util.Map;

/**
 * 权限验证拦截器
 * 依赖jwt组件{@link JWTComponent}
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PermissionInterceptor implements HandlerInterceptor {
    private final JWTComponent jwtComponent;

    // 定义路径前缀与角色的映射关系（一次性初始化）
    private static final Map<String, String> PATH_ROLE_MAP = new HashMap<>() {{
        put("/api/super-admins/", RecUser.ROLE_ADMIN);
        put("/api/college-admins/", RecUser.ROLE_COADMIN);
        put("/api/teachers/", RecUser.ROLE_TEACHER);
        put("/api/students/", RecUser.ROLE_STUDENT);
    }};

    /**
     * 获取token
     * @return 以字符串形式返回token
     */
    private String getToken(HttpServletRequest request) {
        Object tokenOb = request.getHeader("token");
        if (tokenOb==null){
            throw BusinessException.builder()
                    .code(Code.BUSINESS_TOKEN_INCORRECT).build();
        }
        return tokenOb.toString();
    }

    /**
     * 在锁定的api执行前拦截鉴权
     * @return 返回值确定是否放行
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String token=getToken(request);
        //获取路径前缀判断要验证的权限级别
        String requestUri = request.getRequestURI();
        String currentRole = jwtComponent.getData(token,"role").toString();
        Long currentUserId=((Number)jwtComponent.getData(token,"uid")).longValue();

        for (Map.Entry<String, String> entry : PATH_ROLE_MAP.entrySet()) {
            String pathPrefix = entry.getKey();
            String requiredRole = entry.getValue();

            //路径匹配的时候说明要验证的就是当前权限,跟角色进行校验,校验不符则鉴权失败
            if (requestUri.startsWith(pathPrefix)) {
                if (!requiredRole.equals(currentRole)) {
                    throw new BusinessException(Code.BUSINESS_TOKEN_INCORRECT);
                }
                //角色校验通过把id存入线程
                UserIdHolder.setUserId(currentUserId);
                // 角色校验通过，无需继续判断其他路径
                return true;
            }
        }
        // 不匹配任何需要特殊权限的路径，直接放行
        return true;
    }

    /**
     * 请求结束之后关闭资源
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        UserIdHolder.clear();
    }
}
