/** An electric car inherits the number of doors and fuel description from Car. */
public class ElectricCar extends Car {
    private final double batteryKWh;

    public ElectricCar(String brand, int year, int doors, double batteryKWh) {
        super(brand, year, doors, "Electric");
        this.batteryKWh = batteryKWh;
    }

    @Override
    public void startEngine() {
        System.out.println("Electric car: " + brand + " motor activated.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryKWh + " kWh");
    }

    @Override
    public void stopEngine() {
        System.out.println("Electric car: " + brand + " motor deactivated.");
    }
}
