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
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Mahalle adı boş olamaz.");
        }
        adjacency.putIfAbsent(name, new ArrayList<>());
    }

    public void addRoad(String first, String second) {
        validateNeighborhoods(first, second);
        if (!adjacency.get(first).contains(second)) {
            adjacency.get(first).add(second);
        }
        if (!adjacency.get(second).contains(first)) {
            adjacency.get(second).add(first);
        }
    }

    public void removeRoad(String first, String second) {
        validateNeighborhoods(first, second);
        adjacency.get(first).remove(second);
        adjacency.get(second).remove(first);
    }

    private void validateNeighborhoods(String first, String second) {
        if (!adjacency.containsKey(first)) {
            throw new IllegalArgumentException("Mahalle bulunamadı: " + first);
        }
        if (!adjacency.containsKey(second)) {
            throw new IllegalArgumentException("Mahalle bulunamadı: " + second);
        }
    }

    public List<String> bfsOrder(String start) {
        if (!adjacency.containsKey(start)) {
            throw new IllegalArgumentException("Başlangıç mahallesi bulunamadı: " + start);
        }
        List<String> order = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            order.add(current);
            for (String neighbor : adjacency.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return order;
    }

    public List<String> dfsOrder(String start) {
        if (!adjacency.containsKey(start)) {
            throw new IllegalArgumentException("Başlangıç mahallesi bulunamadı: " + start);
        }
        List<String> order = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        dfsRecursive(start, visited, order);
        return order;
    }

    private void dfsRecursive(String current, Set<String> visited, List<String> order) {
        visited.add(current);
        order.add(current);
        for (String neighbor : adjacency.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited, order);
            }
        }
    }

    public List<String> shortestPath(String from, String to) {
        validateNeighborhoods(from, to);
        if (from.equals(to)) {
            return List.of(from);
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        Map<String, String> parentMap = new HashMap<>();

        visited.add(from);
        queue.add(from);

        boolean found = false;
        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(to)) {
                found = true;
                break;
            }
            for (String neighbor : adjacency.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parentMap.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }

        if (!found) {
            return Collections.emptyList();
        }

        List<String> path = new ArrayList<>();
        String step = to;
        while (step != null) {
            path.add(step);
            step = parentMap.get(step);
        }
        Collections.reverse(path);
        return path;
    }
}
