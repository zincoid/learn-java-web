package com.zincoid;

import com.aliyun.oss.AliyunOSSOperator;
import com.example.HeaderParser;
import com.example.TokenParser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class P1SpringBootApplicationTests {

    // @Autowired
    // private TokenParser tokenParser;
    @Autowired
    private HeaderParser headerParser;

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    // @Test
    // void testTokenParser() {
    //     tokenParser.parse();
    // }
    @Test
    void testHeaderParser() {
        headerParser.parse();
    }

    @Test
    void testAliyunOSSOperator() throws Exception {  // 自定义 Starter 测试
        String url = aliyunOSSOperator.upload("hello world".getBytes(), "hello.txt");
        System.out.println(url);
    }
}
