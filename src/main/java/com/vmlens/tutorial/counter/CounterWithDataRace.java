package com.vmlens.tutorial.counter;

public class CounterWithDataRace {

    private int count = 0;

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}
