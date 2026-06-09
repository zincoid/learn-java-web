package com.zincoid.interceptor;

import com.zincoid.utils.CurrentHolder;
import com.zincoid.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

@Slf4j
@Component
public class AuthenticationInterceptor implements HandlerInterceptor
{
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // String reqUri = request.getRequestURI();
        // if (reqUri.contains("/login")) {
        //     log.info("[AuthenticationInterceptor] 登录放行");
        //     return true;
        // }  // 拦截器配置中排除登录接口

        String token = request.getHeader("token");
        if (token == null || token.isEmpty()) {
            log.info("[AuthenticationInterceptor] 未携带令牌");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        try {
            Map<String, Object> claims = JwtUtils.parseToken(token);
            Integer id = (Integer) claims.get("id");
            log.info("[AuthenticationInterceptor] 登录用户 - id={}", id);
            CurrentHolder.setCurrentId(id);
            log.info("[AuthenticationInterceptor] 已存入 ThreadLocal");
        } catch (Exception e) {
            log.info("[AuthenticationInterceptor] 令牌非法");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        log.info("[AuthenticationInterceptor] 令牌合法放行");
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        CurrentHolder.remove();
        log.info("[AuthenticationInterceptor] 已移除 ThreadLocal");
    }
}
