package com.zincoid.controller;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Lazy  // 懒加载 使用时创建
@Scope("singleton")  // 单例作用域
@RestController
public class HelloController
{
    public HelloController() {
        System.out.println("[HelloController] 创建...");
    }

    @RequestMapping("/hello")
    public String hello(String name) {
        return "Hello %s!".formatted(name);
    }
}
