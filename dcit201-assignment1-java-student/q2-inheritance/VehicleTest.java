// Name: Kumi Kingsford
// Student ID: 22482205
// Question 2: Inheritance - Test Program

public class VehicleTest {
    public static void main(String[] args) {
        System.out.println("=== TRANSPORT FARES TEST ===\n");
        
        // Create array of different vehicle types
        Vehicle[] vehicles = new Vehicle[5];
        
        vehicles[0] = new Trotro("GR-1234-24", 15, 5.0, "Madina-Accra");
        vehicles[1] = new Taxi("GT-5678-24", 10.0, true);
        vehicles[2] = new Taxi("GW-9012-24", 8.0, false);
        vehicles[3] = new IntercityBus("AS-3456-24", 50, 20.0, "VIP Jeoun");
        vehicles[4] = new VipBus("BA-7890-24", 45, 25.0, "VVIP Express", true);
        
        double distance = 20.0;
        
        System.out.println("Fare calculation for " + distance + " km trip:\n");
        
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare: GHS %.2f\n", vehicle.calculateFare(distance));
            System.out.println();
        }
    }
}
