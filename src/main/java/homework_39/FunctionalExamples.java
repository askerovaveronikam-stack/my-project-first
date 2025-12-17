package homework_39;

import java.util.Random;
import java.util.function.*;

public class FunctionalExamples {

    // Predicate — негативне число
    public static Predicate<Integer> isNegative =
            n -> n < 0;

    // Predicate — просте число
    public static Predicate<Integer> isPrime = n -> {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    };

    // Consumer — красивий вивід кота
    public static Consumer<Cat> catPrinter = cat -> {
        System.out.println("🐱 КІТ");
        System.out.println("Імʼя: " + cat.getName());
        System.out.println("Вік: " + cat.getAge());
        System.out.println("Колір: " + cat.getColor());
    };

    // Consumer — виводить числа від 0 до N
    public static Consumer<Integer> printNumbersUpTo = n -> {
        for (int i = 0; i <= n; i++) {
            System.out.println(i);
        }
    };

    // Supplier — рандомне число
    public static Supplier<Integer> randomNumber =
            () -> new Random().nextInt(100);

    // Supplier — кидає NullPointerException
    public static Supplier<Object> exceptionSupplier =
            () -> { throw new NullPointerException(); };

    // Supplier — випадковий день тижня
    public static Supplier<String> randomDay = () -> {
        String[] days = {
                "Понеділок", "Вівторок", "Середа",
                "Четвер", "Пʼятниця", "Субота", "Неділя"
        };
        return days[new Random().nextInt(days.length)];
    };

    // Function — int → String
    public static Function<Integer, String> intToString =
            String::valueOf;

    // Function — Cat → Raccoon
    public static Function<Cat, Raccoon> catToRaccoon =
            cat -> new Raccoon("Єнот-" + cat.getName());

    // Function — Double → Long (округлення)
    public static Function<Double, Long> roundDouble =
            Math::round;

    // UnaryOperator — корінь
    public static UnaryOperator<Double> sqrt =
            Math::sqrt;

    // UnaryOperator — факторіал
    public static UnaryOperator<Integer> factorial = n -> {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    };

    // UnaryOperator — Фібоначчі
    public static UnaryOperator<Integer> fibonacci = n -> {
        if (n <= 1) return n;
        int a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            int temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    };
}

