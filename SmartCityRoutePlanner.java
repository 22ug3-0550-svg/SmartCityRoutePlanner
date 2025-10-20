import java.util.Scanner;

public class SmartCityRoutePlanner {
    public static void main(String[] args) {
        Graph graph = new Graph();
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("--- Smart City Route Planner ---");
            System.out.println("1. Add a new location");
            System.out.println("2. Remove a location");
            System.out.println("3. Add a road between locations");
            System.out.println("4. Remove a road");
            System.out.println("5. Display all connections");
            System.out.println("6. Display all locations (using a tree or linked list)");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
                System.out.print("Enter your choice: ");
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            switch (choice) {
                case 1:
                    System.out.print("Enter location name: ");
                    String loc = scanner.nextLine().trim();
                    if (!loc.isEmpty()) {
                        graph.addLocation(loc);
                    } else {
                        System.out.println("Invalid name.");
                    }
                    break;
                case 2:
                    System.out.print("Enter location to remove: ");
                    String locRemove = scanner.nextLine().trim();
                    if (!locRemove.isEmpty()) {
                        graph.removeLocation(locRemove);
                    } else {
                        System.out.println("Invalid name.");
                    }
                    break;
                case 3:
                    System.out.print("Enter from location: ");
                    String from = scanner.nextLine().trim();
                    System.out.print("Enter to location: ");
                    String to = scanner.nextLine().trim();
                    if (!from.isEmpty() && !to.isEmpty()) {
                        graph.addRoad(from, to);
                    } else {
                        System.out.println("Invalid names.");
                    }
                    break;
                case 4:
                    System.out.print("Enter from location: ");
                    String fromRemove = scanner.nextLine().trim();
                    System.out.print("Enter to location: ");
                    String toRemove = scanner.nextLine().trim();
                    if (!fromRemove.isEmpty() && !toRemove.isEmpty()) {
                        graph.removeRoad(fromRemove, toRemove);
                    } else {
                        System.out.println("Invalid names.");
                    }
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);
        scanner.close();
    }
}