public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        if (hasSidecar) {
            System.out.println("Motorcycle " + brand + ": the engine starts (with sidecar)");
        } else {
            System.out.println("Motorcycle " + brand + ": the engine starts (no sidecar)");
        }
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle " + brand + ": the engine is off");
    }
}