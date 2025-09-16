package com.br.swttpch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class NonRepeatableQueue<T extends NonRepeatableQueueAbstractObject> {
    private final List<T> queue;
    private final String[] keySequence;

    NonRepeatableQueue(int count){
        queue = new ArrayList<T>();
        keySequence = new String[count];
    }

    public void push(T obj) {
        addKeyToKeySequence(obj.getKey());
        int currentKeyIndex = 0;
        if(queue.isEmpty()) {
            queue.add(obj);
            return;
        }

        for (int i = 0; i < queue.size(); i++) {
            String currentKeyInSequence = keySequence[currentKeyIndex];

            if(i == queue.size()-1){
                if(!Objects.equals(queue.get(i).getKey(), currentKeyInSequence)){
                    if(obj.getKey().equals(currentKeyInSequence)){
                        queue.add(i,obj);
                        break;
                    }
                }
                queue.add(obj);
                break;
            }

            if(queue.get(i+1).getKey().equals(queue.get(i).getKey())) {
                if(currentKeyInSequence.equals(queue.get(i+1).getKey())){
                    queue.add(obj);
                } else {
                    queue.add(i+1, obj);
                }
                break;
            }

            if(queue.get(i).getKey().equals(currentKeyInSequence)){
                if(currentKeyIndex == keySequence.length -1){
                    currentKeyIndex = 0;
                } else {
                    currentKeyIndex++;
                }
            }
        }
    }

    public T pop(){
        T obj = queue.get(0);
        queue.remove(0);
        return obj;
    }

    private Boolean hasKeyInQueue(String key){
        return queue.stream().anyMatch(test -> test.getKey() == key);
    }

    private Boolean isKeyLastPositionInQueue(String key){
        return queue.get(queue.size() - 1).getKey() == key;
    }

    public String[] getKeys() {
        return queue.stream().map(T::getKey).toArray(String[]::new);
    }

    private void addKeyToKeySequence(String key) {
        if(keySequence[0] == null){
            keySequence[0] = key;
            return;
        }
       if( Arrays.stream(keySequence).filter(el -> el != null && el.equals(key)).count() > 0){
           return;
       }
        for(int i = 0; i < keySequence.length; i++){
            if(keySequence[i] == null) {
                keySequence[i] = key;
                break;
            }
        }
    }


    public String[] getKeySequence() {
        return keySequence;
    }
}
