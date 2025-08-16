// src/test/java/com/deepcode/StringProcess/struct/CharLinkedListTest.java
package com.deepcode.StringProcess.struct;

import com.deepcode.StringProcess.domain.CharObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CharLinkedListTest {
    
    private CharLinkedList charLinkedList;
    
    @BeforeEach
    void setUp() {
        charLinkedList = new CharLinkedList();
    }
    
    @Test
    void testConstructor() {
        // 测试构造函数
        assertNotNull(charLinkedList);
        assertNull(charLinkedList.getHead());
        assertEquals(0, charLinkedList.getSize());
    }
    
    @Test
    void testAppendToEmptyList() {
        // 测试向空链表添加元素
        charLinkedList.append('a');
        
        assertNotNull(charLinkedList.getHead());
        assertEquals(1, charLinkedList.getSize());
        assertEquals('a', charLinkedList.getHead().getCharacter());
        assertEquals(null, charLinkedList.getHead().getPrev());
        assertEquals(null, charLinkedList.getHead().getNext());
    }
    
    @Test
    void testAppendMultipleElements() {
        // 测试添加多个元素
        charLinkedList.append('a');
        charLinkedList.append('b');
        charLinkedList.append('c');
        
        assertEquals(3, charLinkedList.getSize());
        assertEquals('a', charLinkedList.getHead().getCharacter());
        assertEquals('b', charLinkedList.getHead().getNext().getCharacter());
        assertEquals('c', charLinkedList.getHead().getNext().getNext().getCharacter());
    }
    
    @Test
    void testFromStringWithValidString() {
        // 测试从有效字符串创建链表
        charLinkedList.fromString("abc");
        
        assertEquals(3, charLinkedList.getSize());
        assertEquals('a', charLinkedList.getHead().getCharacter());
        assertEquals('b', charLinkedList.getHead().getNext().getCharacter());
        assertEquals('c', charLinkedList.getHead().getNext().getNext().getCharacter());
    }
    
    @Test
    void testFromStringWithEmptyString() {
        // 测试从空字符串创建链表
        charLinkedList.fromString("");
        
        assertEquals(0, charLinkedList.getSize());
        assertNull(charLinkedList.getHead());
    }
    
    @Test
    void testFromStringWithNullString() {
        // 测试从null字符串创建链表
        charLinkedList.fromString(null);
        
        assertEquals(0, charLinkedList.getSize());
        assertNull(charLinkedList.getHead());
    }
    
    @Test
    void testToStringWithElements() {
        // 测试将链表转换为字符串
        charLinkedList.append('a');
        charLinkedList.append('b');
        charLinkedList.append('c');
        
        assertEquals("abc", charLinkedList.toString());
    }
    
    @Test
    void testToStringEmptyList() {
        // 测试将空链表转换为字符串
        assertEquals("", charLinkedList.toString());
    }
    
    @Test
    void testRemoveHeadNode() {
        // 测试删除头节点
        charLinkedList.append('a');
        charLinkedList.append('b');
        charLinkedList.append('c');
        
        CharObject head = charLinkedList.getHead();
        charLinkedList.remove(head);
        
        assertEquals(2, charLinkedList.getSize());
        assertEquals('b', charLinkedList.getHead().getCharacter());
        assertNull(charLinkedList.getHead().getPrev());
    }
    
    @Test
    void testRemoveTailNode() {
        // 测试删除尾节点
        charLinkedList.append('a');
        charLinkedList.append('b');
        charLinkedList.append('c');
        
        CharObject tail = charLinkedList.getHead().getNext().getNext();
        charLinkedList.remove(tail);
        
        assertEquals(2, charLinkedList.getSize());
        assertEquals('b', charLinkedList.getHead().getNext().getCharacter());
        assertNull(charLinkedList.getHead().getNext().getNext());
    }
    
    @Test
    void testRemoveMiddleNode() {
        // 测试删除中间节点
        charLinkedList.append('a');
        charLinkedList.append('b');
        charLinkedList.append('c');
        
        CharObject middle = charLinkedList.getHead().getNext();
        charLinkedList.remove(middle);
        
        assertEquals(2, charLinkedList.getSize());
        assertEquals('a', charLinkedList.getHead().getCharacter());
        assertEquals('c', charLinkedList.getHead().getNext().getCharacter());
        assertEquals('a', charLinkedList.getHead().getNext().getPrev().getCharacter());
    }
    
    @Test
    void testRemoveFromEmptyList() {
        // 测试从空链表删除节点
        CharObject node = new CharObject('a');
        charLinkedList.remove(node);
        
        assertEquals(0, charLinkedList.getSize());
    }
    
    @Test
    void testRemoveNullNode() {
        // 测试删除null节点
        charLinkedList.remove(null);
        
        assertEquals(0, charLinkedList.getSize());
    }
    
    @Test
    void testInsertBeforeHead() {
        // 测试在头节点前插入
        charLinkedList.append('b');
        charLinkedList.append('c');
        
        CharObject head = charLinkedList.getHead();
        charLinkedList.insertBefore(head, 'a');
        
        assertEquals(3, charLinkedList.getSize());
        assertEquals('a', charLinkedList.getHead().getCharacter());
        assertEquals('b', charLinkedList.getHead().getNext().getCharacter());
    }
    
    @Test
    void testInsertBeforeMiddleNode() {
        // 测试在中间节点前插入
        charLinkedList.append('a');
        charLinkedList.append('c');
        
        CharObject middle = charLinkedList.getHead().getNext();
        charLinkedList.insertBefore(middle, 'b');
        
        assertEquals(3, charLinkedList.getSize());
        assertEquals('a', charLinkedList.getHead().getCharacter());
        assertEquals('b', charLinkedList.getHead().getNext().getCharacter());
        assertEquals('c', charLinkedList.getHead().getNext().getNext().getCharacter());
    }
    
    @Test
    void testInsertBeforeNullNode() {
        // 测试在null节点前插入
        charLinkedList.insertBefore(null, 'a');
        
        assertEquals(0, charLinkedList.getSize());
        assertNull(charLinkedList.getHead());
    }
    
    @Test
    void testClear() {
        // 测试清空链表
        charLinkedList.append('a');
        charLinkedList.append('b');
        charLinkedList.append('c');
        
        charLinkedList.clear();
        
        assertEquals(0, charLinkedList.getSize());
        assertNull(charLinkedList.getHead());
    }
    
    @Test
    void testGetSize() {
        // 测试获取链表大小
        assertEquals(0, charLinkedList.getSize());
        
        charLinkedList.append('a');
        assertEquals(1, charLinkedList.getSize());
        
        charLinkedList.append('b');
        assertEquals(2, charLinkedList.getSize());
        
        CharObject node = charLinkedList.getHead();
        charLinkedList.remove(node);
        assertEquals(1, charLinkedList.getSize());
    }
    
    @Test
    void testGetHead() {
        // 测试获取头节点
        assertNull(charLinkedList.getHead());
        
        charLinkedList.append('a');
        assertNotNull(charLinkedList.getHead());
        assertEquals('a', charLinkedList.getHead().getCharacter());
    }
    
    @Test
    void testBidirectionalLinks() {
        // 测试双向链接的正确性
        charLinkedList.append('a');
        charLinkedList.append('b');
        charLinkedList.append('c');
        
        CharObject head = charLinkedList.getHead();
        CharObject second = head.getNext();
        CharObject third = second.getNext();
        
        // 检查前向链接
        assertEquals('a', head.getCharacter());
        assertEquals('b', second.getCharacter());
        assertEquals('c', third.getCharacter());
        assertNull(third.getNext());
        
        // 检查后向链接
        assertNull(head.getPrev());
        assertEquals('a', second.getPrev().getCharacter());
        assertEquals('b', third.getPrev().getCharacter());
    }
}
