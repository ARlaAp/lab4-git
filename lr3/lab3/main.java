import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {
        List<Car> cars = new ArrayList<>();

        // водители
        Driver d1 = new Driver("Иванов И.И.", 10);
        Driver d2 = new Driver("Петров П.П.", 3);
        Driver d3 = new Driver("Сидоров С.С.", 7);

        // двигатели
        Engine e1 = new Engine(120, "Завод им. Ленина");
        Engine e2 = new Engine(90, "Зарубежный завод");
        Engine e3 = new Engine(150, "Завод им. Ленина");

        // автомобили
        cars.add(new Car("Жигули", 1000, d1, e1));
        cars.add(new Car("Москвич", 1100, d2, e2));
        cars.add(new Car("Волга", 1400, d3, e3));

        System.out.println("Водители со стажем > 5 лет:");
        for (Car car : cars) {
            if (car.driver.experience > 5) {
                System.out.println("— " + car.driver.fullName);
            }
        }

        System.out.println("\nАвтомобили с советским двигателем:");
        for (Car car : cars) {
            if (car.engine.manufacturer.contains("Ленин")) {
                System.out.println("— " + car.brand);
            }
        }
    }
}