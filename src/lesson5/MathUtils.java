package lesson5;

/**
 * Создание метод
 * <p>
 * 1 - Модификаторы метода
 * public - публичный, доступен только внутри проекта
 * Protected - доступен только внутри пакета(папки) или наследников(?)
 * (package) - по умолчанию, доступен только внутри пакета
 * private - доступен только внутри текущего класса
 * <p>
 * 2 - static(необязательный)
 * 3 - возвращаемый тип(void - ничего не возвращает, boolean или int и так далее, указывает, что результаты выполнения
 * данного метода будет какое-то значение того или иного типа данных)
 * 4 - название метода (строится в глагольной форме - calсulate, print и так далее)
 * 5 - входящие параметры (передаются внутри (), передаются с указанием типа и названия параметра (String name, int age)
 * 6 - тело метода (тот код, который выполняется в рамках данного метода)
 */
public class MathUtils {

    /**
     * Метод расчета периметра треугольника (с выводом в консоль, не возвращая запчение)
     *
     * @param a длинна стороны a
     * @param b длинна стороны b
     * @param c длинна стороны c
     */

    public static void calculateTrianglePerimeterAndPrint(int a, int b, int c) {
        int perimeter = a + b + c;
        System.out.println("Периметр треугольника - " + perimeter);
    }

    /**
     * Метод расчета периметра треугольника (с возвратом значения - результата выполнения метода)
     *
     * @param a длинна стороны a
     * @param b длинна стороны b
     * @param c длинна стороны c
     */

    public static int calculateTrianglePerimeter(int a, int b, int c) {
        return a + b + c;
    }

    public static int calculateSquarePerimeter(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    public static double calculateCirclePerimeter(int r) {
        return r * 2 * Math.PI;
    }

    public static int calculateTrapezoidPerimeter(int a, int b, int c, int d) {
        return a + b +c + d;
    }

    public static double calculateOvalPerimeter(int a, int b) {
        return Math.PI * (a + b);
    }
}



