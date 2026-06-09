package com.zincoid.controller;

import com.zincoid.pojo.Result;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 会话存储方案
 * 1. 客户端方案 Cookie
 * 2. 服务端方案 Session
 * 3. 令牌方案 Token
 */
@Slf4j
@RestController
public class SessionController
{
    /* === 客户端存储方案 Cookie === */

    @GetMapping("/c1")
    public Result setCookie(HttpServletResponse response) {
        log.info("[SetCookie] set...");
        response.addCookie(new Cookie("login_username","zincoid"));
        return Result.success();
    }

    @GetMapping("/c2")
    public Result getCookies(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        for (Cookie cookie : cookies) {
            if(cookie.getName().equals("login_username")){
                log.info("[GetCookies] login_username: {}", cookie.getValue());
            }
        }
        return Result.success();
    }

    /* =========================== */


    /* === 服务端存储方案 Session === */

    @GetMapping("/s1")
    public Result setSession(HttpSession session) {
        log.info("[SetSession] {}", session.hashCode());
        session.setAttribute("loginUser", "Ray");
        return Result.success();
    }

    @GetMapping("/s2")
    public Result getSession(HttpSession session) {
        log.info("[GetSession] {}", session.hashCode());
        Object loginUser = session.getAttribute("loginUser");
        log.info("[GetSession] loginUser: {}", loginUser);
        return Result.success(loginUser);
    }

    /* =========================== */
}
