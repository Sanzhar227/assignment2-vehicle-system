import java.util.Objects;

/** A driver can be assigned to more than one vehicle. */
public class Driver {
    private final String name;
    private final String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = Objects.requireNonNull(name, "Driver name is required");
        this.licenseNumber = Objects.requireNonNull(licenseNumber, "License number is required");
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License: " + licenseNumber);
    }
}
