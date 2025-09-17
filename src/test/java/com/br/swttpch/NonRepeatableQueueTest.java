package com.br.swttpch;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;

public class NonRepeatableQueueTest {
    private NonRepeatableQueue<NonRepeatableQueueDefaultObject> queue;

    @Before
    public void setUp() {
        queue = new NonRepeatableQueue<>(3);
    }

    private String keysToString(String[] keys) {
        return String.join("", keys);
    }

    @Test
    public void testEmptyQueue() {
        Assert.assertEquals("Queue should be empty", "", keysToString(queue.getKeys()));
        Assert.assertEquals("Sequence should be empty", "", keysToString(queue.getKeysInSequence()));
    }

    @Test
    public void testSingleInsert() {
        queue.push(new NonRepeatableQueueDefaultObject("x", "value"));
        Assert.assertEquals("Single key", "x", keysToString(queue.getKeys()));
        Assert.assertEquals("Single sequence", "x", keysToString(queue.getKeysInSequence()));
    }

    @Test
    public void shouldBeNonRepeatableWithOnlyInsert() {
        String[] keys = {"a", "b", "a", "c", "c", "b", "a", "c", "a", "b"};
        for (int i = 0; i < keys.length; i++) {
            queue.push(new NonRepeatableQueueDefaultObject(keys[i], "value" + (i + 1)));
        }
        Assert.assertEquals("abcabcabca", keysToString(queue.getKeys()));
        Assert.assertEquals("abc", keysToString(queue.getKeysInSequence()));

        for (int i = 0; i < 3; i++) queue.pop();
        Assert.assertEquals("abcabca", keysToString(queue.getKeys()));
        Assert.assertEquals("abc", keysToString(queue.getKeysInSequence()));

        for (int i = 0; i < 3; i++) queue.pop();
        Assert.assertEquals("abca", keysToString(queue.getKeys()));
        Assert.assertEquals("abc", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("bca", keysToString(queue.getKeys()));
        Assert.assertEquals("abc", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("ca", keysToString(queue.getKeys()));
        Assert.assertEquals("ac", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("a", keysToString(queue.getKeys()));
        Assert.assertEquals("a", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("", keysToString(queue.getKeys()));
        Assert.assertEquals("", keysToString(queue.getKeysInSequence()));
    }

    @Test
    public void shouldBeNonRepeatableWithFourKeys() {
        String[] keys = {"a", "b", "c", "c", "d", "b", "a", "b", "c", "c"};
        for (int i = 0; i < keys.length; i++) {
            queue.push(new NonRepeatableQueueDefaultObject(keys[i], "value" + (i + 1)));
        }
        Assert.assertEquals("abcdabcbcc", keysToString(queue.getKeys()));
        Assert.assertEquals("abcd", keysToString(queue.getKeysInSequence()));


        for (int i = 0; i < 4; i++) queue.pop();
        Assert.assertEquals("abcbcc", keysToString(queue.getKeys()));
        Assert.assertEquals("abc", keysToString(queue.getKeysInSequence()));

        for (int i = 0; i < 3; i++) queue.pop();
        Assert.assertEquals("bcc", keysToString(queue.getKeys()));
        Assert.assertEquals("bc", keysToString(queue.getKeysInSequence()));

    }

    @Test
    public void shouldBeNonRepeatableWithFiveKeys() {
        String[] keys = {"a", "b", "c", "c", "d", "b", "e", "e", "a", "b", "c", "c"};
        for (int i = 0; i < keys.length; i++) {
            queue.push(new NonRepeatableQueueDefaultObject(keys[i], "value" + (i + 1)));
        }
        Assert.assertEquals("abcdeabcebcc", keysToString(queue.getKeys()));
        Assert.assertEquals("abcde", keysToString(queue.getKeysInSequence()));

        for (int i = 0; i < 5; i++) queue.pop();
        Assert.assertEquals("abcebcc", keysToString(queue.getKeys()));
        Assert.assertEquals("abce", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("bcebcc", keysToString(queue.getKeys()));
        Assert.assertEquals("bce", keysToString(queue.getKeysInSequence()));

        queue.push(new NonRepeatableQueueDefaultObject("a", "ok"));
        Assert.assertEquals("bceabcc", keysToString(queue.getKeys()));
        Assert.assertEquals("bcea", keysToString(queue.getKeysInSequence()));
    }

    @Test
    public void shouldBeNonRepeatableWithSixKeys() {
        String[] keys = {"a", "b", "c", "c", "d", "b", "e", "b", "f", "e", "a", "f", "b", "c", "c"};
        for (int i = 0; i < keys.length; i++) {
            queue.push(new NonRepeatableQueueDefaultObject(keys[i], "value" + (i + 1)));
        }
        Assert.assertEquals("abcdefabcefbcbc", keysToString(queue.getKeys()));
        Assert.assertEquals("abcdef", keysToString(queue.getKeysInSequence()));

        for (int i = 0; i < 6; i++) queue.pop();
        Assert.assertEquals("abcefbcbc", keysToString(queue.getKeys()));
        Assert.assertEquals("abcef", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("bcefbcbc", keysToString(queue.getKeys()));
        Assert.assertEquals("bcef", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("cefbcbc", keysToString(queue.getKeys()));
        Assert.assertEquals("bcef", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("efbcbc", keysToString(queue.getKeys()));
        Assert.assertEquals("bcef", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("fbcbc", keysToString(queue.getKeys()));
        Assert.assertEquals("bcf", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("bcbc", keysToString(queue.getKeys()));
        Assert.assertEquals("bc", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("cbc", keysToString(queue.getKeys()));
        Assert.assertEquals("bc", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("bc", keysToString(queue.getKeys()));
        Assert.assertEquals("bc", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("c", keysToString(queue.getKeys()));
        Assert.assertEquals("c", keysToString(queue.getKeysInSequence()));

        queue.pop();
        Assert.assertEquals("", keysToString(queue.getKeys()));
        Assert.assertEquals("", keysToString(queue.getKeysInSequence()));
    }
}
