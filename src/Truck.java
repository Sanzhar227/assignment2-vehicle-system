public class Truck extends Vehicle {
    private final double capacity;
    private final int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("Truck: " + brand + " diesel engine started.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " t | Axles: " + numAxles);
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck: " + brand + " diesel engine stopped.");
    }
}
