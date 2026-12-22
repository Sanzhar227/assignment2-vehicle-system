public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 12.5, 3);
        ElectricCar electricCar = new ElectricCar("Nissan", 2024, 5, 40.0);

        Driver arman = new Driver("Arman", "DEMO-01");
        Driver dana = new Driver("Dana", "DEMO-02");
        car.assignDriver(arman);
        motorcycle.assignDriver(arman);
        truck.assignDriver(dana);
        electricCar.assignDriver(dana);

        // The runtime type of each object determines which methods run.
        Vehicle[] fleet = {car, motorcycle, truck, electricCar};
        for (Vehicle vehicle : fleet) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
            System.out.println();
        }
    }
}
