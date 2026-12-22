import java.util.Objects;

public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = Objects.requireNonNull(fuelType, "Fuel type is required");
    }

    @Override
    public void startEngine() {
        System.out.println("Car: " + brand + " engine started.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + " | Fuel: " + fuelType);
    }

    @Override
    public void stopEngine() {
        System.out.println("Car: " + brand + " engine stopped.");
    }
}
