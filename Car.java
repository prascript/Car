// File: Vehicle.java
import java.util.UUID;

// ---------------- Base Class ----------------
class Vehicle {
    // Protected fields (accessible to subclasses)
    protected String brand;
    protected String model;
    protected int year;
    protected String engineType;

    // Private fields (encapsulation)
    private String registrationNumber;
    private boolean isRunning;

    // Default constructor
    public Vehicle() {
        this.brand = "Unknown";
        this.model = "Unknown";
        this.year = 2000;
        this.engineType = "Petrol";
        this.registrationNumber = generateRegistrationNumber();
        this.isRunning = false;
        System.out.println("Vehicle default constructor called");
    }

    // Parameterized constructor
    public Vehicle(String brand, String model, int year, String engineType) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.engineType = engineType;
        this.registrationNumber = generateRegistrationNumber();
        this.isRunning = false;
        System.out.println("Vehicle parameterized constructor called");
    }

    // Generate random registration number
    private String generateRegistrationNumber() {
        return "REG-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }

    // Methods for operations
    public void start() {
        isRunning = true;
        System.out.println("Vehicle started");
    }

    public void stop() {
        isRunning = false;
        System.out.println("Vehicle stopped");
    }

    public String getVehicleInfo() {
        return "Brand: " + brand + ", Model: " + model + ", Year: " + year +
               ", Engine: " + engineType + ", Registration: " + registrationNumber +
               ", Running: " + isRunning;
    }

    public void displaySpecs() {
        System.out.println("Vehicle Specs:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Engine Type: " + engineType);
    }

    // Getters/Setters for private fields
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public boolean isRunning() {
        return isRunning;
    }
}

// ---------------- Derived Class ----------------
public class Car extends Vehicle {
    // Car-specific fields
    private int numberOfDoors;
    private String fuelType;
    private String transmissionType;

    // Default constructor
    public Car() {
        super(); // Call Vehicle default constructor
        this.numberOfDoors = 4;
        this.fuelType = "Petrol";
        this.transmissionType = "Manual";
        System.out.println("Car default constructor called");
    }

    // Parameterized constructor
    public Car(String brand, String model, int year, String engineType,
               int numberOfDoors, String fuelType, String transmissionType) {
        super(brand, model, year, engineType); // Call Vehicle parameterized constructor
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
        this.transmissionType = transmissionType;
        System.out.println("Car parameterized constructor called");
    }

    // Override start()
    @Override
    public void start() {
        super.start(); // Call Vehicle start()
        System.out.println("Car systems check complete");
        System.out.println("Car engine is running smoothly");
    }

    // Override displaySpecs()
    @Override
    public void displaySpecs() {
        super.displaySpecs(); // Vehicle specs
        System.out.println("Car Specs:");
        System.out.println("Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Transmission: " + transmissionType);
    }

    // Car-specific methods
    public void openTrunk() {
        System.out.println("Trunk opened");
    }

    public void playRadio() {
        System.out.println("Radio playing music");
    }

    // Main method (testing everything)
    public static void main(String[] args) {
        // 1. Test constructor chaining
        System.out.println("\n--- Creating Car with default constructor ---");
        Car car1 = new Car();

        System.out.println("\n--- Creating Car with parameterized constructor ---");
        Car car2 = new Car("Toyota", "Corolla", 2022, "Hybrid", 4, "Hybrid", "Automatic");

        // 2. Test inherited fields & methods
        System.out.println("\n--- Testing inherited methods ---");
        System.out.println(car2.getVehicleInfo());
        car2.start();
        car2.stop();

        // 3. Test overridden methods
        System.out.println("\n--- Testing overridden methods ---");
        car2.displaySpecs();

        // 4. Test car-specific methods
        System.out.println("\n--- Testing car-specific methods ---");
        car2.openTrunk();
        car2.playRadio();

        // 5. Test polymorphism
        System.out.println("\n--- Polymorphism Demo ---");
        Vehicle v = new Car("Honda", "Civic", 2023, "Petrol", 4, "Petrol", "Manual");
        v.start(); // Calls Car's overridden start()
        v.displaySpecs(); // Calls Car's overridden displaySpecs()
        System.out.println("Vehicle reference but Car object: " + v.getVehicleInfo());
    }
}
