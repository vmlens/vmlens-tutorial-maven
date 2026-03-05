package com.vmlens.tutorial.counter;

public class CounterWithRaceCondition {

    private volatile int count = 0;

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }

}
