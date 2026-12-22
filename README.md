# Vehicle Management System

## A. Project Overview
The program manages cars, motorcycles and trucks and their drivers. It starts and stops each vehicle's engine, prints vehicle and driver information, and works with all vehicles through one array of the base type Vehicle.

Used concepts:
- **Inheritance:** Car, Motorcycle and Truck extend Vehicle.
- **Abstraction:** Vehicle is abstract with abstract methods startEngine() and stopEngine().
- **Composition / aggregation:** every Vehicle has a Driver; one Driver can be assigned to several vehicles (Aslan drives the Toyota and the Volvo).

## B. Class Hierarchy
- **Vehicle** (abstract superclass): fields brand, year, driver; concrete method displayInfo().
- **Car**: extra fields doors, fuelType.
- **Motorcycle**: extra field hasSidecar.
- **Truck**: extra fields capacity, numAxles.
- **Driver**: fields name, licenseNumber; method displayDriverInfo().

**Overridden methods:** Vehicle declares the abstract methods startEngine() and stopEngine(). Car, Motorcycle and Truck each override both with @Override and print their own message, for example "Toyota: car engine started". Vehicle.displayInfo() is not overridden: all subclasses inherit it as is.

**Access modifiers:** brand and year are protected in Vehicle, so subclasses can use brand directly in their messages. The driver field in Vehicle and the extra fields of the subclasses (doors, fuelType, hasSidecar, capacity, numAxles) are private; the driver is accessed through getDriver() and setDriver(). Classes and methods are public.

## C. How to Compile and Run
```
cd src
javac *.java
java Main
```

## D. Screenshots
![Program output](docs/screenshots/program-output.png)

## E. Reflection

Inheritance simplified the design: brand, year, the constructor and displayInfo() are written once in Vehicle, and Car, Motorcycle and Truck only add their own fields. Method overriding let each subclass customize its behavior: in Main one loop calls v.startEngine() for every vehicle in the Vehicle[] array, and each object prints its own message.

The main challenge was access modifiers. Private fields of Vehicle are not visible in subclasses, so I made brand and year protected. I also had a bug in Car and Driver where a field and a constructor parameter had slightly different names (fueltype and fuelType), so the value was not saved and stayed null.