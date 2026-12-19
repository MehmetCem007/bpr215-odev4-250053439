import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class NeighborhoodGraph {
    private final Map<String, List<String>> adjacency = new HashMap<>();

    public void addNeighborhood(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Mahalle adı boş olamaz.");
        }
        adjacency.putIfAbsent(name, new ArrayList<>());
    }

    public void addRoad(String first, String second) {
        if (!adjacency.containsKey(first) || !adjacency.containsKey(second)) {
            throw new IllegalArgumentException("Yol eklemek için her iki mahalle de grafta bulunmalıdır.");
        }
        List<String> firstNeighbors = adjacency.get(first);
        if (!firstNeighbors.contains(second)) {
            firstNeighbors.add(second);
        }
        List<String> secondNeighbors = adjacency.get(second);
        if (!secondNeighbors.contains(first)) {
            secondNeighbors.add(first);
        }
    }

    public void removeRoad(String first, String second) {
        if (!adjacency.containsKey(first) || !adjacency.containsKey(second)) {
            throw new IllegalArgumentException("Yol kaldırmak için her iki mahalle de grafta bulunmalıdır.");
        }
        adjacency.get(first).remove(second);
        adjacency.get(second).remove(first);
    }

    public List<String> bfsOrder(String start) {
        if (!adjacency.containsKey(start)) {
            throw new IllegalArgumentException("Başlangıç mahallesi bulunamadı: " + start);
        }
        List<String> visitOrder = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();

        visited.add(start);
        queue.offer(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            visitOrder.add(current);
            for (String neighbor : adjacency.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }
        return visitOrder;
    }

    public List<String> dfsOrder(String start) {
        if (!adjacency.containsKey(start)) {
            throw new IllegalArgumentException("Başlangıç mahallesi bulunamadı: " + start);
        }
        List<String> visitOrder = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        dfsRecursive(start, visited, visitOrder);
        return visitOrder;
    }

    private void dfsRecursive(String current, Set<String> visited, List<String> visitOrder) {
        visited.add(current);
        visitOrder.add(current);
        for (String neighbor : adjacency.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited, visitOrder);
            }
        }
    }

    public List<String> shortestPath(String from, String to) {
        if (!adjacency.containsKey(from) || !adjacency.containsKey(to)) {
            return new ArrayList<>();
        }
        if (from.equals(to)) {
            List<String> singleNodePath = new ArrayList<>();
            singleNodePath.add(from);
            return singleNodePath;
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        Map<String, String> cameFrom = new HashMap<>();

        visited.add(from);
        queue.offer(from);

        boolean found = false;
        while (!queue.isEmpty() && !found) {
            String current = queue.poll();
            for (String neighbor : adjacency.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    cameFrom.put(neighbor, current);
                    if (neighbor.equals(to)) {
                        found = true;
                        break;
                    }
                    queue.offer(neighbor);
                }
            }
        }

        if (!found) {
            return new ArrayList<>();
        }

        List<String> path = new ArrayList<>();
        String step = to;
        while (step != null) {
            path.add(step);
            step = cameFrom.get(step);
        }
        Collections.reverse(path);
        return path;
    }
}
