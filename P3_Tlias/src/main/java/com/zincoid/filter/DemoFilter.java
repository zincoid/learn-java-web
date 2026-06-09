package com.zincoid.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@WebFilter("/*")  // 拦截所有请求
public class DemoFilter implements Filter
{
    @Override
    public void init(FilterConfig filterConfig) {
        log.info("[DemoFilter] init...");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws ServletException, IOException {
        log.info("[DemoFilter] before...");
        chain.doFilter(request, response);
        log.info("[DemoFilter] after...");
    }

    @Override
    public void destroy() {
        log.info("[DemoFilter] destroy...");
    }
}
