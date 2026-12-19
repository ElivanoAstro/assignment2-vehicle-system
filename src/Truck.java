public class Truck extends Vehicle {
    private double capacity; // in tons
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("Truck " + brand + ": the engine starts. Capacity: "
                + capacity + " tons, axles: " + numAxles);
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck " + brand + ": the engine is off");
    }
}