package com.zincoid;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class P3TliasApplicationTests {

    // 可替换为 @Slf4j
    private static final Logger log = LoggerFactory.getLogger(P3TliasApplicationTests.class);

    @Test
    void contextLoads() {
    }

    @Test
    void logTest() {
        log.info("info log");
    }

}
