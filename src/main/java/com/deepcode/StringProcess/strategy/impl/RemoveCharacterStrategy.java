package com.deepcode.StringProcess.strategy.impl;


import com.deepcode.StringProcess.domain.CharObject;
import com.deepcode.StringProcess.strategy.CharacterReplacementStrategy;

/**
 * Remove Character Strategy：, if 3 or more consecutive
 * characters are identical, remove them from the string.
 */
public class RemoveCharacterStrategy implements CharacterReplacementStrategy {
    
    @Override
    public char replace(CharObject node, int count) {
        if(node ==null){
            throw new NullPointerException("node is null");
        }
        // 如果连续字符数量小于3，则不替换
        if (count < 3) {
            return node.getCharacter();
        }

        // 如果是第一个字符，则替换为空（删除）
        return '\0'; // 用'\0'表示删除节点
    }

    @Override
    public boolean canReplace(char ch) {
        return ch >= 'a' && ch <= 'z';
    }
}