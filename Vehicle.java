public abstract class Vehicle {
    protected String brand;
    private int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public int getYear() {
        return year;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void showDriver() {
        if (driver == null) {
            System.out.println("No driver assigned to " + brand);
        } else {
            driver.displayDriverInfo();
        }
    }
}
