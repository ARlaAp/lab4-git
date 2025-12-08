public class Car {
    String brand;
    double weight;
    Driver driver;
    Engine engine;

    public Car(String brand, double weight, Driver driver, Engine engine) {
        this.brand = brand;
        this.weight = weight;
        this.driver = driver;
        this.engine = engine;
    }

    @Override
    public String toString() {
        return brand + " (" + weight + " кг), водитель: " + driver + ", двигатель: " + engine;
    }
}