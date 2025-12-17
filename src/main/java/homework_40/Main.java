package homework_40;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Список автомобілів
        List<Car> cars = new ArrayList<>();
        cars.add(new Car(2015, 2.0));
        cars.add(new Car(2010, 1.6));
        cars.add(new Car(2020, 3.0));

        // Сортування списку за роком виробництва
        cars.sort(Comparator.comparingInt(Car::getYearOfManufacture));

        // TreeSet з сортуванням за обʼємом двигуна
        TreeSet<Car> carTreeSet = new TreeSet<>(
                Comparator.comparingDouble(Car::getEngineCapacity)
        );

        carTreeSet.addAll(cars);

        // Вивід
        System.out.println("List:");
        cars.forEach(System.out::println);

        System.out.println("\nTreeSet:");
        carTreeSet.forEach(System.out::println);
    }
}
