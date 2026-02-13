package Lesson18.hm;

import java.util.function.Consumer;

class UppercaseConsumer implements Consumer<String> {
    @Override
    public void accept(String text) {
        System.out.println(text.toUpperCase());
    }
}
