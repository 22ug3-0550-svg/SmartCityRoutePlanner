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
        } else {
            System.out.println("Location already exists.");
        }
    }

    public void removeLocation(String loc) {
        if (locations.search(loc)) {
            // Remove edges first
            for (String neighbor : new ArrayList<>(adjList.get(loc))) {
                adjList.get(neighbor).remove(loc);
            }
            adjList.remove(loc);
            locations.delete(loc);
        } else {
            System.out.println("Location not found.");
        }
    }

    public void displayLocations() {
        System.out.print("All locations (sorted): ");
        locations.stackInOrder();
        System.out.println();
    }

    public void displayConnections() {
        Set<String> visited = new HashSet<>();
        for (String start : new TreeSet<>(adjList.keySet())) { // Sorted for organic look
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

    public void addRoad(String from, String to) {
        if (locations.search(from) && locations.search(to) && !from.equals(to)) {
            if (!adjList.get(from).contains(to)) {
                adjList.get(from).add(to);
                adjList.get(to).add(from); // Undirected
            } else {
                System.out.println("Road already exists.");
            }
        } else {
            System.out.println("One or both locations not found.");
        }
    }

    public void removeRoad(String from, String to) {
        if (locations.search(from) && locations.search(to)) {
            if (adjList.get(from).remove(to)) {
                adjList.get(to).remove(from);
            } else {
                System.out.println("Road not found.");
            }
        } else {
            System.out.println("One or both locations not found.");
        }
    }
}