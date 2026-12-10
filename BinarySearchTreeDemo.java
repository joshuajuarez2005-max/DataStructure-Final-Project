import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class BinarySearchTreeDemo {
    private static class Node {
        final Vehicle vehicle;
        Node left;
        Node right;

        Node(Vehicle vehicle) {
            this.vehicle = vehicle;
        }
    }

    public static void showMenu(List<Vehicle> vehicles, Scanner input) {
        System.out.println("\n--- BINARY SEARCH TREE ---");
        if (vehicles.isEmpty()) {
            System.out.println("There are no vehicles.");
            return;
        }
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
        }

        List<Vehicle> sorted = new ArrayList<>(vehicles);
        sorted.sort(Comparator.comparing(Vehicle::getVehicleID));
        System.out.println("\nInsert middle IDs first to build both sides of the tree:");
        Node root = insertMiddleFirst(null, sorted, 0, sorted.size() - 1);

        System.out.print("\nIn-order traversal: ");
        printInOrder(root);
        System.out.println();

        System.out.print("\nEnter a vehicle ID to search for: ");
        if (input.hasNext()) {
            search(root, input.next().toUpperCase(Locale.ROOT));
        }
    }

    private static Node insertMiddleFirst(Node root, List<Vehicle> sorted, int first, int last) {
        if (first > last) {
            return root;
        }
        int middle = first + (last - first) / 2;
        root = insert(root, sorted.get(middle));
        root = insertMiddleFirst(root, sorted, first, middle - 1);
        return insertMiddleFirst(root, sorted, middle + 1, last);
    }

    private static Node insert(Node node, Vehicle vehicle) {
        String id = vehicle.getVehicleID();
        if (node == null) {
            System.out.println("Inserted " + id);
            return new Node(vehicle);
        }

        String currentID = node.vehicle.getVehicleID();
        int comparison = id.compareTo(currentID);
        if (comparison < 0) {
            System.out.println(id + " < " + currentID + " -> left");
            node.left = insert(node.left, vehicle);
        } else if (comparison > 0) {
            System.out.println(id + " > " + currentID + " -> right");
            node.right = insert(node.right, vehicle);
        }
        return node;
    }

    private static void printInOrder(Node node) {
        if (node == null) {
            return;
        }
        printInOrder(node.left);
        System.out.print(node.vehicle.getVehicleID() + " ");
        printInOrder(node.right);
    }

    private static void search(Node current, String target) {
        while (current != null) {
            String currentID = current.vehicle.getVehicleID();
            int comparison = target.compareTo(currentID);
            System.out.println("Visiting " + currentID);
            if (comparison == 0) {
                System.out.println("FOUND: " + current.vehicle);
                return;
            }
            if (comparison < 0) {
                System.out.println("Target is smaller -> go left");
                current = current.left;
            } else {
                System.out.println("Target is larger -> go right");
                current = current.right;
            }
        }
        System.out.println("NOT FOUND: " + target);
    }
}