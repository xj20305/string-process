// src/test/java/com/deepcode/StringProcess/MainTest.java
package com.deepcode.StringProcess;

import com.deepcode.StringProcess.strategy.impl.RemoveCharacterStrategy;
import com.deepcode.StringProcess.template.impl.ApplyStrategyProcessor;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MainTest {

    @Test
    void testMainMethod() {
        // 捕获系统输出
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        try {
            // 执行main方法
            Main.main(new String[]{});

            // 获取输出内容
            String output = outContent.toString();

            // 验证输出包含预期的内容
            assertTrue(output.contains("aabcccbbad"));
            assertTrue(output.contains("abcccbad"));
            assertTrue(output.contains("aaabbbccc"));
            assertTrue(output.contains("abccbad"));

        } finally {
            // 恢复系统输出
            System.setOut(originalOut);
        }
    }

    @Test
    void testRemoveCharacterStrategy() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        try {
            // 通过反射调用私有方法
            Method method = Main.class.getDeclaredMethod("testRemoveCharacterStrategy");
            method.setAccessible(true);
            method.invoke(null);

            String output = outContent.toString();

            // 验证RemoveCharacterStrategy的输出
            assertTrue(output.contains("d"));
            assertTrue(output.contains("abbad"));
            assertTrue(output.contains("abccbad"));

        } catch (Exception e) {
            fail("Failed to invoke testRemoveCharacterStrategy: " + e.getMessage());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void testPreviousAlphabetCharacterStrategy() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        try {
            // 通过反射调用私有方法
            Method method = Main.class.getDeclaredMethod("testPreviousAlphabetCharacterStrategy");
            method.setAccessible(true);
            method.invoke(null);

            String output = outContent.toString();

            // 验证PreviousAlphabetCharacterStrategy的输出
            assertTrue(output.contains("zd"));
            assertTrue(output.contains("zab"));
            assertTrue(output.contains("abccbad"));

        } catch (Exception e) {
            fail("Failed to invoke testPreviousAlphabetCharacterStrategy: " + e.getMessage());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void testPreviousLocationCharacterStrategy() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        try {
            // 通过反射调用私有方法
            Method method = Main.class.getDeclaredMethod("testPreviousLocationCharacterStrategy");
            method.setAccessible(true);
            method.invoke(null);

            String output = outContent.toString();

            // 验证PreviousLocationCharacterStrategy的输出
            assertTrue(output.contains("d"));
            assertTrue(output.contains("abccbad"));

        } catch (Exception e) {
            fail("Failed to invoke testPreviousLocationCharacterStrategy: " + e.getMessage());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void testPrintProcess() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        try {
            // 通过反射调用私有方法
            Method method = Main.class.getDeclaredMethod("printProcess", String.class, ApplyStrategyProcessor.class);
            method.setAccessible(true);

            ApplyStrategyProcessor processor = new ApplyStrategyProcessor(new RemoveCharacterStrategy());
            method.invoke(null, "test", processor);

            String output = outContent.toString();

            // 验证输出格式
            assertTrue(output.contains("test"));
            assertTrue(output.contains("\n")); // 换行符

        } catch (Exception e) {
            fail("Failed to invoke printProcess: " + e.getMessage());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void contextLoads() {
        // Spring Boot测试上下文加载
        assertNotNull(Main.class);
    }
}