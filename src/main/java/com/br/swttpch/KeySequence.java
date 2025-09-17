package com.br.swttpch;

public class KeySequence {
    private Integer count;
    private Integer position;

    KeySequence(Integer count, Integer position){
        this.count = count;
        this.position = position;
    }

    public Integer getCount() {
        return count;
    }

    public Integer getPosition() {
        return position;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }
}
