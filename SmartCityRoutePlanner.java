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
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            switch (choice) {
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Option not implemented yet.");
            }
        } while (choice != 7);
        scanner.close();
    }
}