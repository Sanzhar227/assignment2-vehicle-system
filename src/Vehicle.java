import java.util.Objects;

/** Common data and operations for all vehicles in the fleet. */
public abstract class Vehicle {
    protected final String brand;
    private final int year;

    protected Vehicle(String brand, int year) {
        this.brand = Objects.requireNonNull(brand, "Brand is required");
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + " | Year: " + year);
    }
}
