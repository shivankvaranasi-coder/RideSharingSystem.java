import java.util.*;

// -----------------------------
// Payment Interface
// -----------------------------
interface PaymentMethod {
    void pay(double amount);
}

class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.printf("Paid ₹%.2f using Credit Card.%n", amount);
    }
}

class CashPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.printf("Paid ₹%.2f in cash.%n", amount);
    }
}

// -----------------------------
// Vehicle Polymorphism
// -----------------------------
abstract class Vehicle {
    public abstract double getRatePerKm();
    public abstract String getType();
}

class Car extends Vehicle {
    public double getRatePerKm() { return 12.0; }
    public String getType() { return "Car"; }
}

class Bike extends Vehicle {
    public double getRatePerKm() { return 5.0; }
    public String getType() { return "Bike"; }
}

class Auto extends Vehicle {
    public double getRatePerKm() { return 8.0; }
    public String getType() { return "Auto"; }
}

// -----------------------------
// User Classes
// -----------------------------
class User {
    protected String name;
    public User(String name) { this.name = name; }
    public String getName() { return name; }
}

class Driver extends User {
    private Vehicle vehicle;
    private List<Integer> ratings = new ArrayList<>();

    public Driver(String name, Vehicle vehicle) {
        super(name);
        this.vehicle = vehicle;
    }

    public Vehicle getVehicle() { return vehicle; }

    public void addRating(int rating) { ratings.add(rating); }

    public double getAvgRating() {
        if (ratings.isEmpty()) return 0.0;
        int sum = 0;
        for (int r : ratings) sum += r;
        return (double) sum / ratings.size();
    }
}

class Rider extends User {
    private PaymentMethod paymentMethod;
    private List<Integer> ratings = new ArrayList<>();

    public Rider(String name, PaymentMethod paymentMethod) {
        super(name);
        this.paymentMethod = paymentMethod;
    }

    public PaymentMethod getPaymentMethod() { return paymentMethod; }

    public void addRating(int rating) { ratings.add(rating); }

    public double getAvgRating() {
        if (ratings.isEmpty()) return 0.0;
        int sum = 0;
        for (int r : ratings) sum += r;
        return (double) sum / ratings.size();
    }
}

// -----------------------------
// Trip Class
// -----------------------------
class Trip {
    private static final double BASE_FARE = 40.0;
    private Driver driver;
    private Rider rider;
    private double distanceKm;
    private double fare;

    public Trip(Driver driver, Rider rider, double distanceKm) {
        this.driver = driver;
        this.rider = rider;
        this.distanceKm = distanceKm;
        this.fare = calculateFare();
    }

    private double calculateFare() {
        double rate = driver.getVehicle().getRatePerKm();
        return BASE_FARE + rate * distanceKm;
    }

    public void completeTrip(int driverRating, int riderRating) {
        System.out.printf("Trip completed: %s with %s%n", rider.getName(), driver.getName());
        System.out.printf("Vehicle: %s%n", driver.getVehicle().getType());
        System.out.printf("Distance: %.2f km%n", distanceKm);
        System.out.printf("Fare: ₹%.2f%n", fare);
        rider.getPaymentMethod().pay(fare);
        driver.addRating(driverRating);
        rider.addRating(riderRating);
        System.out.printf("Driver New Average Rating: %.2f%n", driver.getAvgRating());
        System.out.printf("Rider New Average Rating: %.2f%n", rider.getAvgRating());
    }
}

// -----------------------------
// Sample Usage (Main)
// -----------------------------
 class RideSharingSystem {
    public static void main(String[] args) {
        // Vehicles
        Vehicle car = new Car();
        Vehicle bike = new Bike();
        Vehicle auto = new Auto();

        // Users
        Driver driver1 = new Driver("Amit", car);
        Driver driver2 = new Driver("Rohit", bike);
        Rider rider1 = new Rider("Priya", new CreditCardPayment());
        Rider rider2 = new Rider("Raj", new CashPayment());

        // Trips
        Trip trip1 = new Trip(driver1, rider1, 10);
        trip1.completeTrip(5, 4);

        System.out.println("---");

        Trip trip2 = new Trip(driver2, rider2, 3.5);
        trip2.completeTrip(4, 5);
    }
}
