package com.zincoid;

import com.example.EnableHeaderConfig;
import com.example.HeaderConfig;
import com.example.MyImportSelector;
import com.example.TokenParser;
import com.zincoid.pojo.MyBean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;

/**
 * 启动类
 */

/* === 自动配置 === */

// 方案一(繁琐): @Component + @ComponentScan 扫描指定包下的类组件
// @ComponentScan(basePackages = {"com.zincoid", "com.example"})

// 方案二: @Import 导入
// @Import(TokenParser.class)  // 普通类
// @Import(HeaderConfig.class)  // 配置类
// @Import(MyImportSelector.class)  // ImportSelector实现类
@EnableHeaderConfig  // 第三方提供的 @Import 封装注解

/* =============== */

@SpringBootApplication  // @ComponentScan + @Configuration + @EnableAutoConfiguration
public class P1SpringBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(P1SpringBootApplication.class, args);
    }

    // 建议在独立配置类中注册
    @Bean  // 注册第三方Bean 名称为方法名
    public MyBean myBean1() {  // 可注入其他Bean至参数
        return new MyBean();
    }

}
