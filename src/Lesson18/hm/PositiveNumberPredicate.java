package Lesson18.hm;

import java.util.function.Predicate;

class PositiveNumberPredicate implements Predicate<Integer> {
    @Override
    public boolean test(Integer number) {
        return number > 0;
    }
}