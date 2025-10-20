import java.util.*;

public class Graph {
    private Map<String, List<String>> adjList;
    private AVLTree locations;

    public Graph() {
        adjList = new HashMap<>();
        locations = new AVLTree();
    }

    public void addLocation(String loc) {
        if (!locations.search(loc)) {
            locations.insert(loc);
            adjList.put(loc, new ArrayList<>());
        }
    }

    public void removeLocation(String loc) {
        // Placeholder
    }

    public void displayLocations() {
        System.out.print("All locations (sorted): ");
        locations.stackInOrder();
        System.out.println();
    }

    // More placeholders
}