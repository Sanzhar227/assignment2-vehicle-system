import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/** Run with java -cp out VehicleSystemTest. No test framework is required. */
public class VehicleSystemTest {
    public static void main(String[] args) {
        checkVehicle(new Car("Ford", 2018, 2, "Petrol"),
                "Car: Ford engine started.", "Brand: Ford | Year: 2018",
                "Doors: 2 | Fuel: Petrol", "Car: Ford engine stopped.");
        checkVehicle(new Motorcycle("Ural", 2019, true),
                "Motorcycle: Ural engine started.", "Brand: Ural | Year: 2019",
                "Sidecar: yes", "Motorcycle: Ural engine stopped.");
        checkVehicle(new Truck("MAN", 2016, 8.5, 2),
                "Truck: MAN diesel engine started.", "Brand: MAN | Year: 2016",
                "Capacity: 8.5 t | Axles: 2", "Truck: MAN diesel engine stopped.");
        checkVehicle(new ElectricCar("Kia", 2023, 5, 64.0),
                "Electric car: Kia motor activated.", "Brand: Kia | Year: 2023",
                "Doors: 5 | Fuel: Electric", "Battery: 64.0 kWh",
                "Electric car: Kia motor deactivated.");
        checkDrivers();
        checkMain();
        System.out.println("All checks passed.");
    }

    private static void checkVehicle(Vehicle vehicle, String... expectedLines) {
        String output = capture(() -> {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        });
        String type = vehicle.getClass().getSimpleName();
        check(output.equals(String.join("\n", expectedLines)), type + " constructor and overrides");
    }

    private static void checkDrivers() {
        Car car = new Car("Ford", 2018, 2, "Petrol");
        Truck truck = new Truck("MAN", 2016, 8.5, 2);
        Driver first = new Driver("Alex", "TEST-1");
        Driver second = new Driver("Sam", "TEST-2");
        check(capture(car::displayDriverInfo).equals("Driver: not assigned"),
                "Vehicle without a driver");

        car.assignDriver(first);
        truck.assignDriver(first);
        check(car.getDriver() == first && truck.getDriver() == first,
                "Two vehicles share the same Driver object");
        car.assignDriver(second);
        check(truck.getDriver() == first && car.getDriver() == second
                && capture(car::displayDriverInfo).equals("Driver: Sam | License: TEST-2"),
                "Changing one assignment leaves the other intact");
        car.assignDriver(null);
        check(car.getDriver() == null && truck.getDriver() == first
                && capture(car::displayDriverInfo).equals("Driver: not assigned"),
                "Clearing a driver is safe");
    }

    private static void checkMain() {
        String[] blocks = capture(() -> Main.main(new String[0])).split("\n\n");
        check(blocks.length == 4
                && blocks[0].startsWith("Car: Toyota engine started.")
                && blocks[1].startsWith("Motorcycle: Honda engine started.")
                && blocks[1].contains("Sidecar: no")
                && blocks[2].startsWith("Truck: Volvo diesel engine started.")
                && blocks[3].startsWith("Electric car: Nissan motor activated."),
                "Main visits all four vehicle types in order");
        for (int i = 0; i < blocks.length; i++) {
            String driver = i < 2 ? "Arman | License: DEMO-01" : "Dana | License: DEMO-02";
            int info = blocks[i].indexOf("Brand: ");
            int assignment = blocks[i].indexOf("Driver: " + driver);
            int stop = blocks[i].indexOf(i == 3 ? "motor deactivated." : "engine stopped.");
            if (info < 1 || assignment <= info || stop <= assignment) {
                throw new AssertionError("Unexpected sequence for vehicle " + (i + 1));
            }
        }
        System.out.println("PASS  Each vehicle shows its details and driver before stopping");
    }

    // Capture only the operation being checked and always restore standard output.
    private static String capture(Runnable operation) {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream temporary = new PrintStream(bytes)) {
            System.setOut(temporary);
            operation.run();
        } finally {
            System.setOut(original);
        }
        return bytes.toString().replace("\r\n", "\n").trim();
    }

    private static void check(boolean passed, String description) {
        if (!passed) {
            throw new AssertionError(description);
        }
        System.out.println("PASS  " + description);
    }
}
