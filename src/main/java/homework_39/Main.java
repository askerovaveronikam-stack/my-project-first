package homework_39;

public class Main {

    public static void main(String[] args) {

        System.out.println("Negative -5: " +
                FunctionalExamples.isNegative.test(-5));

        System.out.println("Prime 7: " +
                FunctionalExamples.isPrime.test(7));

        Cat cat = new Cat("Барсик", 3, "Рудий");
        FunctionalExamples.catPrinter.accept(cat);

        System.out.println("Random number: " +
                FunctionalExamples.randomNumber.get());

        System.out.println("Random day: " +
                FunctionalExamples.randomDay.get());

        System.out.println("42 to String: " +
                FunctionalExamples.intToString.apply(42));

        System.out.println("Round 4.6: " +
                FunctionalExamples.roundDouble.apply(4.6));

        System.out.println("Factorial 5: " +
                FunctionalExamples.factorial.apply(5));

        System.out.println("Fibonacci 7: " +
                FunctionalExamples.fibonacci.apply(7));

        FunctionalExamples.printNumbersUpTo.accept(5);
    }
}
