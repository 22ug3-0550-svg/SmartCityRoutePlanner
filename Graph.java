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
        // Placeholder for full remove
    }

    public void displayLocations() {
        System.out.print("All locations (sorted): ");
        locations.stackInOrder();
        System.out.println();
    }

    public void displayConnections() {
        Set<String> visited = new HashSet<>();
        for (String start : adjList.keySet()) {
            if (!visited.contains(start)) {
                System.out.println("Component starting from " + start + ":");
                Queue<String> queue = new LinkedList<>();
                queue.add(start);
                visited.add(start);
                while (!queue.isEmpty()) {
                    String current = queue.poll();
                    System.out.print(current + " connected to: ");
                    for (String neighbor : adjList.get(current)) {
                        System.out.print(neighbor + " ");
                        if (!visited.contains(neighbor)) {
                            visited.add(neighbor);
                            queue.add(neighbor);
                        }
                    }
                    System.out.println();
                }
                System.out.println();
            }
        }
    }

    // Placeholders for add/remove road
    public void addRoad(String from, String to) {
        // Placeholder
    }

    public void removeRoad(String from, String to) {
        // Placeholder
    }
}