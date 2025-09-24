package com.br.swttpch;


import java.util.*;

public class NonRepeatableQueue<T extends NonRepeatableQueueAbstractObject> {
    private final HashMap<String, KeySequence> keySequenceHashMap;
    private final HashMap<Integer, List<T>> queueHashMap;

    NonRepeatableQueue(){
        keySequenceHashMap = new HashMap<String, KeySequence>();
        queueHashMap = new HashMap<Integer, List<T>>();
    }

    public void push(T obj) {
        addKeyToKeySequence(obj.getKey());

        int lastIndexOfSliceOfQueue = keySequenceHashMap.get(obj.getKey()).getCount();
        List<T> sliceOfQueue = queueHashMap.get(lastIndexOfSliceOfQueue);
        if(sliceOfQueue == null) {
            sliceOfQueue = new ArrayList<>();
            sliceOfQueue.add(obj);
            queueHashMap.put(lastIndexOfSliceOfQueue, sliceOfQueue);
            return;
        }
        sliceOfQueue.add(obj);
        sortSliceOfQueueBasedOnKeySequence(sliceOfQueue);
        queueHashMap.put(lastIndexOfSliceOfQueue, sliceOfQueue);
    }

    public T pop(){
        List<T> arr = queueHashMap.get(1);
        T retornable = arr.get(0);
        arr.remove(0);
        queueHashMap.put(1, arr);
        if(arr.isEmpty()){
            recalculateQueueHash();
        }
        removeKeyFromKeySequence(retornable.getKey());
        return retornable;
    }

    private void recalculateQueueHash(){
        queueHashMap.remove(1);
        for (int i = 1; i <= queueHashMap.size(); i++) {
            queueHashMap.put(i, queueHashMap.get(i+1));
        }
        queueHashMap.remove(queueHashMap.size());
    }

    private void removeKeyFromKeySequence(String key){
        KeySequence count = keySequenceHashMap.get(key);
        if(count.getCount() == 1) {
            keySequenceHashMap.remove(key);
           for(String temp : keySequenceHashMap.keySet()){
               if(keySequenceHashMap.get(temp).getPosition() < count.getPosition()){
                   continue;
               }
               KeySequence temporary = keySequenceHashMap.get(temp);
               temporary.setPosition(temporary.getPosition() - 1);
               keySequenceHashMap.put(temp, temporary);
           }
           return;
        }
        count.setCount(count.getCount() -1 );

        keySequenceHashMap.put(key, count);
    }

    public String[] getKeys() {
        List<String> list = new ArrayList<>();
        for (List<T> arr : queueHashMap.values()){
            for(T obj : arr){
                list.add(obj.getKey());
            }
        }
        return list.stream().map(String::toString).toArray(String[]::new);
    }

    public String[] getKeysInSequence() {
        String[] list = new String[keySequenceHashMap.size()];
        for(String key : keySequenceHashMap.keySet()){
            KeySequence keySequence1 = keySequenceHashMap.get(key);
            list[keySequence1.getPosition() -1 ] = key;
        }
        return list;
    }

    private void sortSliceOfQueueBasedOnKeySequence(List<T> sliceOfQueue) {
        int sliceOfQueueSize = sliceOfQueue.size();
        for (int i = sliceOfQueueSize - 1; i >0; i--) {
            int currentKeyIndex = getIndexOfKeyInKeySequence(sliceOfQueue.get(i).getKey());
            int previousKeyIndex = getIndexOfKeyInKeySequence(sliceOfQueue.get(i-1).getKey());

            if(currentKeyIndex < previousKeyIndex) {
                T temporaryObject = sliceOfQueue.get(i - 1);
                sliceOfQueue.remove(i-1);
                sliceOfQueue.add(i, temporaryObject);
            }
        }
    }


    private int getIndexOfKeyInKeySequence(String key){
        for (int i = 0; i < keySequenceHashMap.size(); i++) {
            if(key.equals(keySequenceHashMap.keySet().toArray()[i])){
                String keyInner = (String) keySequenceHashMap.keySet().toArray()[i];
                int position = keySequenceHashMap.get(keyInner).getPosition();
                return position -1;
            }
        }
        return -1;
    }

    private void addKeyToKeySequence(String key) {
        if(keySequenceHashMap.containsKey(key)){
            KeySequence keySequence1 = keySequenceHashMap.get(key);
            keySequence1.setCount(keySequence1.getCount() + 1);
            keySequenceHashMap.put(key, keySequence1);
            return;
        }

        keySequenceHashMap.put(key, new KeySequence(1, keySequenceHashMap.size() + 1));
    }
}
