package com.zincoid;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;

// @ServletComponentScan  // 扫描 Servlet Filter Listener
@SpringBootApplication
public class P3TliasApplication {

    public static void main(String[] args) {
        SpringApplication.run(P3TliasApplication.class, args);
    }

}
