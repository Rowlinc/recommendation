package com.morgan.recommendationdemo01.config;

import com.morgan.recommendationdemo01.component.interceptor.PermissionInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * webmvc配置类
 * 配置需要的功能
 */
@Configuration
@RequiredArgsConstructor
public class WebMVCConfig implements WebMvcConfigurer {
    private final PermissionInterceptor permissionInterceptor;

    /**
     * 注册拦截器
     * 拦截api下所有的接口
     * 放行api/open下的接口,开放api都存在里面
     * @param registry 拦截器注册器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(permissionInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/open/**");
    }
}
