package Lesson18.hm;

import java.util.function.Function;

class SquareFunction implements Function<Integer, Integer> {
    @Override
    public Integer apply(Integer number) {
        return number * number;
    }
}

