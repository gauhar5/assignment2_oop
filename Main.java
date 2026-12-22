public class Main {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", 2022, 4, "Petrol");
        Vehicle motorcycle = new Motorcycle("Yamaha", 2021, false);
        Vehicle truck = new Truck("Volvo", 2019, 18.5, 3);

        Driver aruzhan = new Driver("Aruzhan", "KZ-1001");
        Driver daniyar = new Driver("Daniyar", "KZ-1002");

        assign(car, aruzhan);
        assign(motorcycle, aruzhan);
        assign(truck, daniyar);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle v : vehicles) {
            if (v == null) continue;
            System.out.println("------------------------------");
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            v.showDriver();
        }

        System.out.println("------------------------------");
        System.out.println("Vehicles assigned to Aruzhan: " + aruzhan.vehicleCount);
        System.out.println("Vehicles assigned to Daniyar: " + daniyar.vehicleCount);
    }

    private static void assign(Vehicle vehicle, Driver driver) {
        if (vehicle != null && driver != null && vehicle.getDriver() == null) {
            vehicle.setDriver(driver);
            driver.vehicleCount++;
        }
    }
}
