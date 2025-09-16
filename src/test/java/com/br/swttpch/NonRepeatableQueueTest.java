package com.br.swttpch;


import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;

public class NonRepeatableQueueTest {
    NonRepeatableQueue<NonRepeatableQueueDefaultObject> queue = new NonRepeatableQueue<NonRepeatableQueueDefaultObject>(3);

    @Test
    public void shouldBeNonRepeatableWithOnlyInsert(){
        queue.push(new NonRepeatableQueueDefaultObject("a", "value1"));
        queue.push(new NonRepeatableQueueDefaultObject("b", "value2"));
        queue.push(new NonRepeatableQueueDefaultObject("a", "value3"));
        queue.push(new NonRepeatableQueueDefaultObject("c", "value4"));
        queue.push(new NonRepeatableQueueDefaultObject("c", "value5"));
        queue.push(new NonRepeatableQueueDefaultObject("b", "value6"));
        queue.push(new NonRepeatableQueueDefaultObject("a", "value7"));
        queue.push(new NonRepeatableQueueDefaultObject("c", "value8"));
        String currentKeys = Arrays.stream(queue.getKeys()).reduce("", (partialString, key) -> partialString + key);
        Assert.assertEquals("abcabcac", currentKeys);
    }
}
