// Name: Kumi Kingsford
// Student ID: 22482205
// Question 2: Inheritance

public class Taxi extends Vehicle {
    private boolean airConditioned;
    
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare); // Taxi always has capacity of 4
        this.airConditioned = airConditioned;
    }
    
    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare *= 1.20; // 20% increase for A/C
        }
        return fare;
    }
    
    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
