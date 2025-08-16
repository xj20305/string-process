// src/test/java/com/deepcode/StringProcess/template/impl/ApplyStrategyProcessorTest.java
package com.deepcode.StringProcess.template.impl;

import com.deepcode.StringProcess.strategy.impl.PreviousAlphabetCharacterStrategy;
import com.deepcode.StringProcess.strategy.impl.PreviousLocationCharacterStrategy;
import com.deepcode.StringProcess.strategy.impl.RemoveCharacterStrategy;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplyStrategyProcessorTest {

    @Test
    void testProcessStringWithRemoveStrategy() {
        ApplyStrategyProcessor processor = new ApplyStrategyProcessor(new RemoveCharacterStrategy());

        // 根据Main.java中的测试用例
        assertEquals("dc", processor.processString("dmmmc"));
        assertEquals("ddc", processor.processString("dmmmdc"));
        assertEquals("", processor.processString("aaabbbccc"));
        assertEquals("abccbad", processor.processString("abccbad"));
        assertEquals("", processor.processString(""));
        assertEquals("a", processor.processString("a"));
        assertNull(processor.processString(null));
    }

    @Test
    void testProcessStringWithPreviousAlphabetCharacterStrategy() {
        ApplyStrategyProcessor processor = new ApplyStrategyProcessor(new PreviousAlphabetCharacterStrategy());

        // 根据Main.java中的测试用例
        assertEquals("dlc", processor.processString("dmmmc"));
        assertEquals("dldc", processor.processString("dmmmdc"));
        assertEquals("zab", processor.processString("aaabbbccc"));
        assertEquals("abccbad", processor.processString("abccbad"));
    }

    @Test
    void testProcessStringWithPreviousLocationCharacterStrategy() {
        ApplyStrategyProcessor processor = new ApplyStrategyProcessor(new PreviousLocationCharacterStrategy());

        // 根据Main.java中的测试用例
        assertEquals("ddc", processor.processString("dmmmc"));
        assertEquals("c", processor.processString("dmmmdc"));
        assertEquals("", processor.processString("aaabbbccc"));
        assertEquals("abccbad", processor.processString("abccbad"));
    }

    @Test
    void testConstructorWithNullStrategy() {
        assertThrows(NullPointerException.class, () -> {
            new ApplyStrategyProcessor(null);
        });
    }
}
