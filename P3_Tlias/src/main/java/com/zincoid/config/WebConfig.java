package com.zincoid.config;

import com.zincoid.interceptor.AuthenticationInterceptor;
import com.zincoid.interceptor.DemoInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration  // 配置类 自带 @Component
public class WebConfig implements WebMvcConfigurer
{
    @Autowired
    private DemoInterceptor demoInterceptor;
    @Autowired
    private AuthenticationInterceptor authenticationInterceptor;

    @Override
    public void addInterceptors(org.springframework.web.servlet.config.annotation.InterceptorRegistry registry) {
        // registry.addInterceptor(demoInterceptor)
        //         .addPathPatterns("/**");
        registry.addInterceptor(authenticationInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/login");
    }
}
