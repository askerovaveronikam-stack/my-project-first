package homework_41;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Ivan", 19, 3.8));
        students.add(new Student("Olena", 21, 4.5));
        students.add(new Student("Petro", 22, 5.0));
        students.add(new Student("Anna", 20, 4.2));
        students.add(new Student("Oleg", 23, 3.9));

        // 1. Фільтруємо студентів з grade < 4.0
        System.out.println("Студенти з оцінкою менше 4.0:");
        for (Student s : students) {
            if (s.getGrade() < 4.0) {
                System.out.println(s.getName());
            }
        }

        // 2. Знаходимо студента з найвищою оцінкою
        Student bestStudent = students.getFirst();
        for (Student s : students) {
            if (s.getGrade() > bestStudent.getGrade()) {
                bestStudent = s;
            }
        }
        System.out.println("\nНайвища оцінка у: " + bestStudent.getName());

        // 3. Підрахунок студентів старших за 20 років
        int count = 0;
        for (Student s : students) {
            if (s.getAge() > 20) {
                count++;
            }
        }
        System.out.println("\nКількість студентів старших за 20: " + count);

        // 4. Список імен, відсортований за оцінкою (спадання)
        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.getGrade(), s1.getGrade());
            }
        });

        System.out.println("\nІмена студентів за спаданням оцінки:");
        for (Student s : students) {
            System.out.println(s.getName());
        }

        // 5. Чи є студент з оцінкою 5.0
        boolean hasPerfect = false;
        for (Student s : students) {
            if (s.getGrade() == 5.0) {
                hasPerfect = true;
                break;
            }
        }
        System.out.println("\nЄ студент з оцінкою 5.0: " + hasPerfect);

        // 6. Імена студентів з оцінкою більше 4.0
        System.out.println("\nСтуденти з оцінкою більше 4.0:");
        for (Student s : students) {
            if (s.getGrade() > 4.0) {
                System.out.println(s.getName());
            }
        }
    }
}

