public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Aslan", "KZ12345");
        Driver driver2= new Driver("Bekzat", "KZ54321");

        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Kawasaki", 2025, false);
        Truck truck = new Truck ("Volvo", 2023, 600.5, 5);

        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        // One array of the base type holds all vehicle types
        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();

            // Null check: a vehicle may have no driver
            if (v.getDriver() != null) {
                v.getDriver().displayDriverInfo();
            } else {
                System.out.println("No driver assigned");
            }
        }
    }
}