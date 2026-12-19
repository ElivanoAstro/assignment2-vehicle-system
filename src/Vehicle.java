public abstract class Vehicle {
    // protected: subclasses (Car, Motorcycle, Truck) can use these fields
    protected String brand;
    protected int year;

    // a vehicle has a driver (can be null if there is no driver)
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        driver = null; // no driver at the start
    }

    // abstract methods: no body, every subclass must write its own
    public abstract void startEngine();

    public abstract void stopEngine();

    // concrete method: the same for all vehicles
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    // prints the driver info, and checks null so the program does not crash
    public void showDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned");
        }
    }
}