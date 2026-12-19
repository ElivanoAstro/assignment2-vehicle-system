public class Main {
    public static void main(String[] args) {
        // 1. create vehicles
        Car car1 = new Car("Toyota", 2020, 4, "Petrol");
        Car car2 = new Car("Kia", 2018, 4, "Diesel");
        Motorcycle bike = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Volvo", 2019, 12.5, 3);

        // 2. create drivers
        Driver d1 = new Driver("Aidar Nurlanov", "KZ-1001");
        Driver d2 = new Driver("Dana Karimova", "KZ-1002");

        // 3. assign drivers to vehicles
        car1.setDriver(d1);
        bike.setDriver(d1);   // the same driver d1 drives two vehicles
        truck.setDriver(d2);
        // car2 has no driver on purpose (null)

        // 4. array of Vehicle: it stores different types
        Vehicle[] vehicles = {car1, car2, bike, truck};

        // 5. loop through the array
        for (int i = 0; i < vehicles.length; i++) {
            if (vehicles[i] != null) {
                vehicles[i].startEngine();
                vehicles[i].displayInfo();
                vehicles[i].stopEngine();
                // 6. driver info
                vehicles[i].showDriver();
                System.out.println();
            }
        }
    }
}