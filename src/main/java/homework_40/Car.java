package homework_40;

public class Car {
    private int yearOfManufacture;
    private double engineCapacity;

    public Car(int yearOfManufacture, double engineCapacity) {
        this.yearOfManufacture = yearOfManufacture;
        this.engineCapacity = engineCapacity;
    }

    public int getYearOfManufacture() {
        return yearOfManufacture;
    }

    public double getEngineCapacity() {
        return engineCapacity;
    }

    @Override
    public String toString() {
        return "Car{" +
                "year=" + yearOfManufacture +
                ", engine=" + engineCapacity +
                '}';
    }
}

