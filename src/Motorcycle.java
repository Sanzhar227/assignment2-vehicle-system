public class Motorcycle extends Vehicle {
    private final boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle: " + brand + " engine started.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sidecar: " + (hasSidecar ? "yes" : "no"));
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle: " + brand + " engine stopped.");
    }
}
