package Lesson18.hm;

import java.util.function.Supplier;

// 4. Реализация Supplier через отдельный класс
class TimestampSupplier implements Supplier<String> {
    @Override
    public String get() {
        return "Текущее время: " + System.currentTimeMillis();
    }
}

