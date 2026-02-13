package Lesson18.hm;

import java.util.function.UnaryOperator;

class SquareOperator implements UnaryOperator<Integer> {
    @Override
    public Integer apply(Integer number) {
        return number * number;
    }
}
