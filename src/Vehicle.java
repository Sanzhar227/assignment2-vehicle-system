import java.util.Objects;

/** Common data and operations for all vehicles in the fleet. */
public abstract class Vehicle {
    protected final String brand;
    private final int year;
    private final DriverAssignment assignment = new DriverAssignment();

    protected Vehicle(String brand, int year) {
        this.brand = Objects.requireNonNull(brand, "Brand is required");
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + " | Year: " + year);
    }

    // Package access lets Main manage assignments. Passing null clears the driver.
    void assignDriver(Driver driver) {
        assignment.driver = driver;
    }

    public Driver getDriver() {
        return assignment.driver;
    }

    public void displayDriverInfo() {
        assignment.display();
    }

    // A vehicle owns its assignment, but the driver can be shared.
    private static class DriverAssignment {
        private Driver driver;

        private void display() {
            if (driver == null) {
                System.out.println("Driver: not assigned");
            } else {
                driver.displayDriverInfo();
            }
        }
    }
}
