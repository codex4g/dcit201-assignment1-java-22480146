/*
 * Name: Ntremah Prince Obeng
 * Student ID: 22480146
 * Question: 2-Inheritance
 */

public class VehicleTest {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 5.00, "Madina to Circle"),
                new Taxi("GR-5678-25", 10.00, true),
                new IntercityBus("GR-9012-26", 45, 30.00, "STC"),
                new VipBus("GR-3456-27", 30, 50.00, "VIP Jeoun", true)
        };

        System.out.println("----- TRANSPORT FARE TEST -----");

        for (Vehicle vehicle : vehicles) {

            System.out.println("\n" + vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicle.calculateFare(20));
        }

        System.out.println("\n===== TEST COMPLETED =====");
    }
}