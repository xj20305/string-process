// src/test/java/com/deepcode/StringProcess/strategy/impl/PreviousLocationCharacterStrategyTest.java
package com.deepcode.StringProcess.strategy.impl;

import com.deepcode.StringProcess.domain.CharObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PreviousLocationCharacterStrategyTest {
    
    private PreviousLocationCharacterStrategy strategy;
    
    @BeforeEach
    void setUp() {
        strategy = new PreviousLocationCharacterStrategy();
    }
    
    @Test
    void testCanReplaceWithValidLowercaseLetters() {
        // 测试所有小写字母都应该可以替换
        for (char ch = 'a'; ch <= 'z'; ch++) {
            assertTrue(strategy.canReplace(ch), 
                "Character '" + ch + "' should be replaceable");
        }
    }
    
    @Test
    void testCanReplaceWithInvalidCharacters() {
        // 测试大写字母不应该可以替换
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            assertFalse(strategy.canReplace(ch), 
                "Character '" + ch + "' should not be replaceable");
        }
        
        // 测试数字不应该可以替换
        for (char ch = '0'; ch <= '9'; ch++) {
            assertFalse(strategy.canReplace(ch), 
                "Character '" + ch + "' should not be replaceable");
        }
        
        // 测试特殊字符不应该可以替换
        char[] specialChars = {' ', '!', '@', '#', '$', '%', '^', '&', '*', '(', ')', '-', '_', '=', '+'};
        for (char ch : specialChars) {
            assertFalse(strategy.canReplace(ch), 
                "Character '" + ch + "' should not be replaceable");
        }
    }
    
    @Test
    void testReplaceWithVariousCounts() {
        CharObject node = new CharObject('b');
        
        // 测试各种计数情况
        assertEquals('b', strategy.replace(node, 1));
        assertEquals('b', strategy.replace(node, 2));
        assertEquals('\0', strategy.replace(node, 3));
        assertEquals('\0', strategy.replace(node, 4));
    }
    
    @Test
    void testReplaceWithNullNode() {
        // 测试null节点情况
        assertThrows(NullPointerException.class, () -> {
            strategy.replace(null, 1);
        });
    }
}
