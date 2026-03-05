package com.vmlens.tutorial.counter;

import com.vmlens.api.AllInterleavings;
import org.junit.jupiter.api.Test;

import static com.vmlens.api.Runner.runParallel;
import static org.hamcrest.CoreMatchers.either;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class CounterWithDataRaceCT {

    @Test
    public void parallelIncrement()  {
        try (AllInterleavings allInterleavings = new AllInterleavings("counterWithDataRace.parallelIncrement")) {
            while (allInterleavings.hasNext()) {
                CounterWithDataRace counter = new CounterWithDataRace();
                runParallel(counter::increment,
                            counter::increment);
                assertThat(counter.getCount(),is(2))  ;
            }
        }
    }

    @Test
    public void parallelIncrementAndGet()  {
        try (AllInterleavings allInterleavings = new AllInterleavings("counterWithDataRace.parallelIncrementAndGet")) {
            while (allInterleavings.hasNext()) {
                CounterWithDataRace counter = new CounterWithDataRace();
                runParallel(counter::increment,
                        () -> assertThat(counter.getCount(),either(is(1)).or(is(2))) );
            }
        }
    }

}
