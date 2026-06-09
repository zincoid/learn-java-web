package com.zincoid.config;

import com.zincoid.pojo.MyBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CommonConfig
{
    @Bean  // 注册第三方Bean 名称为方法名
    public MyBean myBean2() {  // 可注入其他Bean至参数
        return new MyBean();
    }
}
