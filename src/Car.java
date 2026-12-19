public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // call the constructor of Vehicle
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car " + brand + ": the engine starts with a key. Fuel: "
                + fuelType + ", doors: " + doors);
    }

    @Override
    public void stopEngine() {
        System.out.println("Car " + brand + ": the engine is off");
    }
}