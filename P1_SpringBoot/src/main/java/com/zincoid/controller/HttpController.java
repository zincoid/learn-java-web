package com.zincoid.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class HttpController
{
    // 请求

    @RequestMapping("/request")
    public String request(HttpServletRequest request) {
        System.out.println("================== HTTP REQUEST ==================");
        System.out.println("Method: " + request.getMethod());
        System.out.println("URL: " + request.getRequestURL());
        System.out.println("URI: " + request.getRequestURI());
        System.out.println("Query String: " + request.getQueryString());
        System.out.println("Protocol: " + request.getProtocol());
        System.out.println("Scheme: " + request.getScheme());
        System.out.println("Server Name: " + request.getServerName());
        System.out.println("Server Port: " + request.getServerPort());
        System.out.println("Remote Address: " + request.getRemoteAddr());
        System.out.println("Remote Host: " + request.getRemoteHost());
        System.out.println("Remote Port: " + request.getRemotePort());
        System.out.println("Local Address: " + request.getLocalAddr());
        System.out.println("Local Name: " + request.getLocalName());
        System.out.println("Local Port: " + request.getLocalPort());
        System.out.println("Content Type: " + request.getContentType());
        System.out.println("==================================================");
        System.out.println("name=" + request.getParameter("name"));
        System.out.println("age=" + request.getParameter("age"));
        System.out.println("==================================================");
        return "OK";
    }

    // 响应

    @RequestMapping("/response")  // 方式1 基于HttpServletResponse封装
    public void response(HttpServletResponse response) throws IOException {
        System.out.println("================== HTTP RESPONSE ==================");
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("name", "Zincoid");
        response.getWriter().write("<h1>Hello World</h1>");
        System.out.println("Response...");
        System.out.println("===================================================");
    }

    @RequestMapping("/_response")  // 方式2 基于ResponseEntity封装
    public ResponseEntity<String> _response() {
        System.out.println("================== HTTP RESPONSE ==================");
        System.out.println("ResponseEntity...");
        System.out.println("===================================================");
        return ResponseEntity.status(HttpServletResponse.SC_OK)
                .header("name", "Zincoid")
                .body("<h1>Hello World</h1>");
    }
}
