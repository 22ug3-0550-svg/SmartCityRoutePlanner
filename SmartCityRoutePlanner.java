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
                System.out.println("Invalid input. Enter a number 1-7.");
                scanner.next();
                System.out.print("Enter your choice: ");
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            if (choice < 1 || choice > 7) {
                System.out.println("Choice must be 1-7.");
                continue;
            }
            switch (choice) {
                case 1:
                    System.out.print("Enter location name: ");
                    String loc = scanner.nextLine().trim();
                    if (!loc.isEmpty() && loc.matches("[a-zA-Z0-9 ]+")) {
                        graph.addLocation(loc);
                    } else {
                        System.out.println("Invalid name (use letters, numbers, spaces).");
                    }
                    break;
                case 2:
                    System.out.print("Enter location to remove: ");
                    String locRemove = scanner.nextLine().trim();
                    if (!locRemove.isEmpty() && locRemove.matches("[a-zA-Z0-9 ]+")) {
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
                    if (!from.isEmpty() && !to.isEmpty() && from.matches("[a-zA-Z0-9 ]+") && to.matches("[a-zA-Z0-9 ]+")) {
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
                    if (!fromRemove.isEmpty() && !toRemove.isEmpty() && fromRemove.matches("[a-zA-Z0-9 ]+") && toRemove.matches("[a-zA-Z0-9 ]+")) {
                        graph.removeRoad(fromRemove, toRemove);
                    } else {
                        System.out.println("Invalid names.");
                    }
                    break;
                case 5:
                    graph.displayConnections();
                    break;
                case 6:
                    graph.displayLocations();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
            }
        } while (choice != 7);
        scanner.close();
    }
}