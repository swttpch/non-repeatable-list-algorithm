package com.br.swttpch;


import java.util.*;

public class NonRepeatableQueue<T extends NonRepeatableQueueAbstractObject> {
    private HashMap<String, KeySequence> keySequence;
    private final HashMap<Integer, List<T>> queueHash;

    NonRepeatableQueue(int count){
        keySequence = new HashMap<String, KeySequence>();
        queueHash = new HashMap<Integer, List<T>>();
    }

    public void push(T obj) {
        addKeyToKeySequence(obj.getKey());

        int count = keySequence.get(obj.getKey()).getCount();
        List<T> list = queueHash.get(count);
        if(list == null) {
            list = new ArrayList<>();
            list.add(obj);
            queueHash.put(count, list);
            return;
        }
        list.add(obj);
        sortByKeySequence(list);
        queueHash.put(count, list);
    }

    public T pop(){
        List<T> arr = queueHash.get(1);
        T retornable = arr.get(0);
        arr.remove(0);
        queueHash.put(1, arr);
        if(arr.isEmpty()){
            recalculateQueueHash();
        }
        removeKeyFromKeySequence(retornable.getKey());
        return retornable;
    }

    private void recalculateQueueHash(){
        queueHash.remove(1);
        for (int i = 1; i <= queueHash.size(); i++) {
            queueHash.put(i, queueHash.get(i+1));
        }
        queueHash.remove(queueHash.size());
    }

    private void removeKeyFromKeySequence(String key){
        KeySequence count = keySequence.get(key);
        if(count.getCount() == 1) {
            keySequence.remove(key);
           for(String temp : keySequence.keySet()){
               if(keySequence.get(temp).getPosition() < count.getPosition()){
                   continue;
               }
               KeySequence temporary = keySequence.get(temp);
               temporary.setPosition(temporary.getPosition() - 1);
               keySequence.put(temp, temporary);
           }
           return;
        }
        count.setCount(count.getCount() -1 );

        keySequence.put(key, count);
    }

    public String[] getKeys() {
        List<String> list = new ArrayList<>();
        for (List<T> arr : queueHash.values()){
            for(T obj : arr){
                list.add(obj.getKey());
            }
        }
        return list.stream().map(String::toString).toArray(String[]::new);
    }

    public String[] getKeysInSequence() {
        String[] list = new String[keySequence.size()];
        for(String key : keySequence.keySet()){
            KeySequence keySequence1 = keySequence.get(key);
            list[keySequence1.getPosition() -1 ] = key;
        }
        return list;
    }

    private void sortByKeySequence(List<T> list) {
        int listSize = list.size();
        for (int i = listSize - 1; i >0; i--) {
            int indexOfCurrentKey = getIndexOfKeyInKeySequence(list.get(i).getKey());
            int indexOfPreviousKey = getIndexOfKeyInKeySequence(list.get(i-1).getKey());

            if(indexOfCurrentKey < indexOfPreviousKey) {
                T temp = list.get(i - 1);
                list.remove(i-1);
                list.add(i, temp);
            }
        }
    }


    private int getIndexOfKeyInKeySequence(String key){
        for (int i = 0; i < keySequence.size(); i++) {
            if(key.equals(keySequence.keySet().toArray()[i])){
                String keyInner = (String) keySequence.keySet().toArray()[i];
                int position = keySequence.get(keyInner).getPosition();
                return position -1;
            }
        }
        return -1;
    }

    private void addKeyToKeySequence(String key) {
        if(keySequence.containsKey(key)){
            KeySequence keySequence1 = keySequence.get(key);
            keySequence1.setCount(keySequence1.getCount() + 1);
            keySequence.put(key, keySequence1);
            return;
        }

        keySequence.put(key, new KeySequence(1,keySequence.size() + 1));
    }
}
