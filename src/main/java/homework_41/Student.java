package homework_41;

public class Student {
    private final String name;
    private final int age;
    private final double grade;

    // конструктор
    public Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    // геттери
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGrade() {
        return grade;
    }
}
