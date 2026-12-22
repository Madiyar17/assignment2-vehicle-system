public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        // constructor chaining: sets brand and year in Vehicle
        super(brand, year);
        this.doors=doors;
        this.fuelType=fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + ": car engine started");
    }

    @Override
    public void stopEngine(){
        System.out.println(brand + ": car engine stopped");
    }
}