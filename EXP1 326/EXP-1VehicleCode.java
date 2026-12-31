package JAVAExperiments;

class Vehicle {
    // Fields
    private String brand;
    private String model;
    private int year;
    private double price;

    // 1. Default constructor
    public Vehicle() {
        this("Unknown", "Unknown", 0, 0.0);
        System.out.println("Default constructor called");
    }

    // 2. Overloaded: brand only
    public Vehicle(String brand) {
        this(brand, "Unknown", 0, 0.0);
        System.out.println("One-argument constructor called");
    }

    // 3. Overloaded: brand and model
    public Vehicle(String brand, String model) {
        this(brand, model, 0, 0.0);
        System.out.println("Two-argument constructor called");
    }

    // 4. Parameterised: all fields
    public Vehicle(String brand, String model, int year, double price) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    // 5. Copy constructor
    public Vehicle(Vehicle other) {
        this(other.brand, other.model, other.year, other.price);
        System.out.println("Copy constructor called");
    }

    public void display() {
        System.out.printf("Brand: %s | Model: %s | Year: %d | Price: Rs. %.2f%n%n",
                brand, model, year, price);
    }
}

public class Exp1 {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle();
        v1.display();

        Vehicle v2 = new Vehicle("Honda");
        v2.display();

        Vehicle v3 = new Vehicle("Tata", "Nexon");
        v3.display();

        Vehicle v4 = new Vehicle("Maruti", "Swift", 2025, 750000.00);
        System.out.println("Four-argument constructor called");
        v4.display();

        Vehicle v5 = new Vehicle(v4);
        v5.display();
    }
}
