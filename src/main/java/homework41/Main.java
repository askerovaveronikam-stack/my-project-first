package homework41;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Ivan", 19, 3.8));
        students.add(new Student("Olena", 21, 4.5));
        students.add(new Student("Petro", 22, 5.0));
        students.add(new Student("Anna", 20, 4.2));
        students.add(new Student("Oleg", 23, 3.9));

        // 1. Фільтр: grade < 4.0
        List<Student> lowGradeStudents = students.stream()
                .filter(s -> s.getGrade() < 4.0)
                .collect(Collectors.toList());

        System.out.println("Студенти з оцінкою менше 4.0:");
        lowGradeStudents.forEach(s -> System.out.println(s.getName()));

        // 2. Студент з найвищою оцінкою
        Student bestStudent = students.stream()
                .max(Comparator.comparingDouble(Student::getGrade))
                .orElse(null);

        if (bestStudent != null) {
            System.out.println("\nНайвища оцінка у: " + bestStudent.getName());
        }

        // 3. Кількість студентів старших за 20
        long countOlderThan20 = students.stream()
                .filter(s -> s.getAge() > 20)
                .count();

        System.out.println("\nКількість студентів старших за 20: " + countOlderThan20);

        // 4. Список імен, відсортований за оцінкою (спадання)
        List<String> sortedNames = students.stream()
                .sorted(Comparator.comparingDouble(Student::getGrade).reversed())
                .map(Student::getName)
                .collect(Collectors.toList());

        System.out.println("\nІмена студентів за спаданням оцінки:");
        sortedNames.forEach(System.out::println);

        // 5. Чи є студент з оцінкою 5.0
        boolean hasPerfectStudent = students.stream()
                .anyMatch(s -> s.getGrade() == 5.0);

        System.out.println("\nЄ студент з оцінкою 5.0: " + hasPerfectStudent);

        // 6. Імена студентів з оцінкою більше 4.0
        System.out.println("\nСтуденти з оцінкою більше 4.0:");
        students.stream()
                .filter(s -> s.getGrade() > 4.0)
                .map(Student::getName)
                .forEach(System.out::println);
    }
}

