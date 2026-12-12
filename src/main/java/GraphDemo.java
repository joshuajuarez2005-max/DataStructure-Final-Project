import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class GraphDemo {
    public static void showMenu(List<Vehicle> vehicles, Scanner input) {
        Map<String, List<String>> neighbors = new LinkedHashMap<>();

        System.out.println("\n--- VEHICLE GRAPH ---");
        System.out.println("Each vehicle is a vertex. Vehicles of the same brand share an edge.");
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
            neighbors.put(vehicle.getVehicleID(), new ArrayList<>());
        }

        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle first = vehicles.get(i);
            for (int j = i + 1; j < vehicles.size(); j++) {
                Vehicle second = vehicles.get(j);
                if (first.getBrand().equalsIgnoreCase(second.getBrand())) {
                    String firstID = first.getVehicleID();
                    String secondID = second.getVehicleID();
                    neighbors.get(firstID).add(secondID);
                    neighbors.get(secondID).add(firstID);
                    System.out.println("Connected " + firstID + " <-> " + secondID);
                }
            }
        }

        System.out.println("\nAdjacency lists:");
        for (Map.Entry<String, List<String>> entry : neighbors.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.print("\nEnter a vehicle ID to see its neighbors: ");
        if (!input.hasNext()) {
            return;
        }
        String id = input.next().toUpperCase(Locale.ROOT);
        List<String> connected = neighbors.get(id);
        if (connected == null) {
            System.out.println("NOT FOUND: " + id);
        } else {
            System.out.println(id + " is connected to " + connected);
        }
    }
}