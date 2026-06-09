package com.zincoid.filter;

import com.zincoid.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@WebFilter("/*")  // 拦截所有请求
public class AuthenticationFilter implements Filter
{
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws ServletException, IOException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String reqUri = req.getRequestURI();

        if (reqUri.contains("/login")) {
            log.info("[AuthenticationFilter] 登录放行");
            chain.doFilter(request, response);
            return;
        }

        String token = req.getHeader("token");
        if (token == null || token.isEmpty()) {
            log.info("[AuthenticationFilter] 未携带令牌");
            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        try {
            JwtUtils.parseToken(token);
        } catch (Exception e) {
            log.info("[AuthenticationFilter] 令牌非法");
            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        log.info("[AuthenticationFilter] 令牌合法放行");
        chain.doFilter(request, response);
    }
}
