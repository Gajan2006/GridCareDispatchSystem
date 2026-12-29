import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class RoadGraph {
    private final Map<String, Map<String, Integer>> adjacencyList =
            new LinkedHashMap<>();

    public void addLocation(String location) {
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Location cannot be empty.");
        }

        adjacencyList.putIfAbsent(location.trim(), new LinkedHashMap<>());
    }

    public void addRoad(String locationA, String locationB, int travelMinutes) {
        if (!adjacencyList.containsKey(locationA)
                || !adjacencyList.containsKey(locationB)) {
            throw new IllegalArgumentException(
                    "Both road locations must exist in the graph.");
        }

        if (travelMinutes <= 0) {
            throw new IllegalArgumentException(
                    "Road travel time must be positive.");
        }

        if (locationA.equals(locationB)) {
            throw new IllegalArgumentException(
                    "A road must connect two different locations.");
        }

        // Roads are represented as two-way connections.
        adjacencyList.get(locationA).put(locationB, travelMinutes);
        adjacencyList.get(locationB).put(locationA, travelMinutes);
    }

    public boolean containsLocation(String location) {
        return adjacencyList.containsKey(location);
    }

    public Set<String> getLocations() {
        return Collections.unmodifiableSet(
                new LinkedHashSet<>(adjacencyList.keySet()));
    }

    public Map<String, Integer> getNeighbours(String location) {
        Map<String, Integer> neighbours = adjacencyList.get(location);

        if (neighbours == null) {
            throw new IllegalArgumentException(
                    "Unknown location: " + location);
        }

        return Collections.unmodifiableMap(neighbours);
    }
}

