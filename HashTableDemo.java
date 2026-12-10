import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class HashTableDemo {
    private static final int BUCKET_COUNT = 7;

    public static void showMenu(List<Vehicle> vehicles, Scanner input) {
        List<List<Vehicle>> buckets = new ArrayList<>();
        for (int i = 0; i < BUCKET_COUNT; i++) {
            buckets.add(new ArrayList<>());
        }

        System.out.println("\n--- HASH TABLE ---");
        for (Vehicle vehicle : vehicles) {
            int index = bucketIndex(vehicle.getVehicleID());
            List<Vehicle> bucket = buckets.get(index);
            System.out.println(vehicle + " -> bucket " + index
                    + (bucket.isEmpty() ? "" : " (collision, chain the entry)"));
            bucket.add(vehicle);
        }

        System.out.println("\nBuckets:");
        for (int i = 0; i < BUCKET_COUNT; i++) {
            System.out.println(i + ": " + buckets.get(i));
        }

        System.out.print("\nEnter a vehicle ID to look up: ");
        if (!input.hasNext()) {
            return;
        }
        String target = input.next().toUpperCase(Locale.ROOT);
        int index = bucketIndex(target);
        System.out.println("Hash the key -> check bucket " + index);

        for (Vehicle vehicle : buckets.get(index)) {
            System.out.println("Checking " + vehicle.getVehicleID());
            if (target.equals(vehicle.getVehicleID())) {
                System.out.println("FOUND: " + vehicle);
                return;
            }
        }
        System.out.println("NOT FOUND: " + target);
    }

    private static int bucketIndex(String key) {
        return Math.floorMod(key.hashCode(), BUCKET_COUNT);
    }
}