# Vehicle Management System

**Assignment 2 · Java object-oriented programming**

A Toyota car and a Honda motorcycle share one driver. A Volvo truck and a Nissan electric car share another. This console program starts each vehicle, prints its details and driver, then stops it. All four go through the same loop in [Main.java](src/Main.java).

## Compile and run

Use a JDK with both `javac` and `java` on your path. The project was tested with JDK 21 and uses only the Java standard library. Run these commands from the repository root.

~~~sh
javac -d out src/*.java
java -cp out Main
~~~

The program uses fixed sample data and requires no input. Look for four blocks of output. The first two show Arman with license `DEMO-01`. The last two show Dana with license `DEMO-02`. All names and license numbers are examples.

## Class hierarchy

[Vehicle](src/Vehicle.java) is abstract. Its constructor stores the brand and year, and its concrete `displayInfo()` method prints them. Every concrete vehicle must provide implementations of `startEngine()` and `stopEngine()`, either directly or by inheritance.

![UML showing Vehicle, three direct subclasses, ElectricCar under Car, and the driver assignment relationships](docs/uml-diagram.png)

| Class | Direct parent | Additional data | Behavior in the demo |
| --- | --- | --- | --- |
| [Car](src/Car.java) | Vehicle | Door count and fuel type | Starts a petrol car and prints its four doors. |
| [Motorcycle](src/Motorcycle.java) | Vehicle | Whether a sidecar is fitted | Reports that the Honda has no sidecar. |
| [Truck](src/Truck.java) | Vehicle | Capacity in tonnes and number of axles | Starts a diesel engine and reports 12.5 tonnes and three axles. |
| [ElectricCar](src/ElectricCar.java) | Car | Battery capacity in kWh | Activates an electric motor and adds the battery capacity to the car details. |

### Constructor chaining and overriding

The three direct subclasses call `super(brand, year)`. An `ElectricCar` is an indirect subclass of `Vehicle`. Its constructor first delegates to `Car` with the fuel type set to `"Electric"`, and `Car` passes the brand and year to `Vehicle`.

The call to `vehicle.displayInfo()` in the loop illustrates **polymorphism**. When the object is a Nissan, Java selects `ElectricCar.displayInfo()`. Its call to `super.displayInfo()` runs the car implementation, which first prints the common vehicle details. The result has three lines of specifications in order — brand and year, doors and fuel, then battery capacity. The loop never needs to check the vehicle type.

### Drivers and ownership

- **Composition.** Each vehicle creates and owns one private `DriverAssignment` object. It keeps that object for its lifetime, even when the driver changes.
- **Aggregation.** A [Driver](src/Driver.java) exists independently. The Toyota and the Honda refer to the same `arman` object. Reassigning the Toyota only changes the reference in its own assignment.
- **Missing data.** Every vehicle in the demo has a driver. Before assignment or after `assignDriver(null)`, the program prints `Driver: not assigned`. Constructors reject null values for required text fields with a descriptive message.

### Access modifiers

| Access | Example | Reason |
| --- | --- | --- |
| `private` | `year`, `assignment`, `licenseNumber` | The owning class controls how it stores or displays these values. |
| `protected` | `brand` and the `Vehicle` constructor | Subclasses can initialize the parent and use the brand in their engine messages. The same package also has access. |
| Package-private (no modifier) | `assignDriver(Driver)` | The main program can manage assignments because it shares the vehicles' package. |
| `public` | `startEngine()`, `displayInfo()`, `displayDriverInfo()`, `stopEngine()` | Every vehicle exposes the operations needed by the loop. |

## Program output

The first two vehicles share a driver but print different specifications. The electric car is the only vehicle that prints a battery capacity.

<img src="docs/screenshots/fleet.png" width="630" alt="Main run showing all four vehicles with their assigned drivers, engine messages and details">

## Tests

Run [VehicleSystemTest](tests/VehicleSystemTest.java) from the repository root.

~~~sh
javac -d out src/*.java tests/VehicleSystemTest.java
java -cp out VehicleSystemTest
~~~

The ten checks cover each concrete class separately, driver sharing and reassignment, missing drivers, and the order of the full array traversal. The individual cases use different brands and years from the demo to check that the constructors pass the supplied values through the hierarchy. A failed check throws an `AssertionError`.

<img src="docs/screenshots/checks.png" width="756" alt="All ten checks passed, with exit code zero">

Both screenshots show the Java processes' standard output and exit codes in a Swing output viewer.

## Reflection

The electric car shows where inheritance saved the most work. Its constructor reuses the door count from `Car` and the brand and year from `Vehicle`. Its display method only adds one line about the battery. Overriding the engine methods also lets the output describe an electric motor accurately while keeping the loop in `Main` unchanged.

The tricky part of choosing between `protected` and default access is that both work from the same package. A successful call from `Main` alone cannot show the difference. If the project were split into named packages, a subclass in another package could still use its inherited `protected` brand, while the package-private assignment method would be unavailable there. Keeping the year private and printing it in the base class avoids giving every subclass direct access to it.
