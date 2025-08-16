package com.deepcode.StringProcess.strategy.impl;

import com.deepcode.StringProcess.domain.CharObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RemoveCharacterStrategyTest {

    private RemoveCharacterStrategy strategy;

    @BeforeEach
    void setUp() {
        strategy = new RemoveCharacterStrategy();
    }

    @Test
    void testCanReplace() {
        // 测试可以替换的小写字母
        for (char ch = 'a'; ch <= 'z'; ch++) {
            assertTrue(strategy.canReplace(ch), "Should be able to replace lowercase letter: " + ch);
        }

        // 测试不能替换的字符
        assertFalse(strategy.canReplace('A')); // 大写字母
        assertFalse(strategy.canReplace('0')); // 数字
        assertFalse(strategy.canReplace(' ')); // 空格
        assertFalse(strategy.canReplace('@')); // 特殊字符
        assertFalse(strategy.canReplace('\0')); // 空字符
    }

    @Test
    void testReplace() {
        CharObject node = new CharObject('a');

        // 测试少于3个连续字符的情况，应该返回原字符
        assertEquals('a', strategy.replace(node, 1));
        assertEquals('a', strategy.replace(node, 2));

        // 测试3个或更多连续字符的情况，应该返回'\0'表示删除
        assertEquals('\0', strategy.replace(node, 3));
        assertEquals('\0', strategy.replace(node, 4));
        assertEquals('\0', strategy.replace(node, 10));
    }

    @Test
    void testReplaceWithNullNode() {
        // 测试节点为null的情况
        assertThrows(NullPointerException.class, () -> {
            strategy.replace(null, 3);
        });
    }
}
