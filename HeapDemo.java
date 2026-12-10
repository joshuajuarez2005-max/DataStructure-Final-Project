import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class HeapDemo {
    public static void showMenu(List<Vehicle> vehicles, Scanner input) {
        PriorityQueue<Vehicle> heap = new PriorityQueue<>(
                Comparator.comparingDouble(Vehicle::getPrice)
                        .thenComparing(Vehicle::getVehicleID));

        System.out.println("\n--- MIN-HEAP (LOWEST PRICE FIRST) ---");
        for (Vehicle vehicle : vehicles) {
            heap.offer(vehicle);
            System.out.println("Added " + vehicle);
            System.out.println("Heap root is now " + heap.peek());
        }

        if (heap.isEmpty()) {
            System.out.println("There are no vehicles.");
            return;
        }

        System.out.println("\nRemove the cheapest vehicle:");
        System.out.println("Removed: " + heap.poll());
        System.out.println("Vehicles remaining: " + heap.size());
        if (!heap.isEmpty()) {
            System.out.println("New heap root: " + heap.peek());
        }
    }
}