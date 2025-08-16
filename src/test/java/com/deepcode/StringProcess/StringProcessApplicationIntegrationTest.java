// src/test/java/com/deepcode/StringProcess/StringProcessApplicationIntegrationTest.java
package com.deepcode.StringProcess;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class StringProcessApplicationIntegrationTest {

    @Test
    void applicationContextLoads() {
        // 确保应用上下文加载成功
        ApplicationContext context = SpringApplication.run(StringProcessApplication.class);
        assertThat(context).isNotNull();
    }


    private void assertDoesNotThrow(Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception e) {
            throw new AssertionError("Unexpected exception thrown: " + e.getMessage(), e);
        }
    }
}
