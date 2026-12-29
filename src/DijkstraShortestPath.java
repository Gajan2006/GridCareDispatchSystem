import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class DijkstraShortestPath {
    private final RoadGraph graph;

    public DijkstraShortestPath(RoadGraph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Road graph is required.");
        }

        this.graph = graph;
    }

    public RouteResult findShortestPath(String start, String destination) {
        if (!graph.containsLocation(start)) {
            throw new IllegalArgumentException(
                    "Unknown starting location: " + start);
        }

        if (!graph.containsLocation(destination)) {
            throw new IllegalArgumentException(
                    "Unknown destination location: " + destination);
        }

        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        Set<String> settled = new HashSet<>();

        for (String location : graph.getLocations()) {
            distances.put(location, Integer.MAX_VALUE);
        }

        distances.put(start, 0);

        PriorityQueue<NodeDistance> queue = new PriorityQueue<>(
                Comparator.comparingInt(node -> node.distance));

        queue.add(new NodeDistance(start, 0));

        while (!queue.isEmpty()) {
            NodeDistance current = queue.poll();

            if (current.distance != distances.get(current.location)) {
                continue; // Ignore an outdated queue entry.
            }

            if (!settled.add(current.location)) {
                continue;
            }

            if (current.location.equals(destination)) {
                break;
            }

            for (Map.Entry<String, Integer> edge :
                    graph.getNeighbours(current.location).entrySet()) {

                String neighbour = edge.getKey();
                int roadTime = edge.getValue();

                if (settled.contains(neighbour)) {
                    continue;
                }

                int candidate = current.distance + roadTime;

                if (candidate < distances.get(neighbour)) {
                    distances.put(neighbour, candidate);
                    previous.put(neighbour, current.location);
                    queue.add(new NodeDistance(neighbour, candidate));
                }
            }
        }

        int totalMinutes = distances.get(destination);

        if (totalMinutes == Integer.MAX_VALUE) {
            return RouteResult.unreachable(start, destination);
        }

        List<String> path = new ArrayList<>();
        String step = destination;

        while (step != null) {
            path.add(step);

            if (step.equals(start)) {
                break;
            }

            step = previous.get(step);
        }

        Collections.reverse(path);

        if (path.isEmpty() || !path.get(0).equals(start)) {
            return RouteResult.unreachable(start, destination);
        }

        return RouteResult.reachable(
                start, destination, path, totalMinutes);
    }

    private static class NodeDistance {
        private final String location;
        private final int distance;

        private NodeDistance(String location, int distance) {
            this.location = location;
            this.distance = distance;
        }
    }

    public static class RouteResult {
        private final String start;
        private final String destination;
        private final List<String> path;
        private final int travelMinutes;
        private final boolean reachable;

        private RouteResult(String start, String destination,
                            List<String> path, int travelMinutes,
                            boolean reachable) {
            this.start = start;
            this.destination = destination;
            this.path = Collections.unmodifiableList(
                    new ArrayList<>(path));
            this.travelMinutes = travelMinutes;
            this.reachable = reachable;
        }

        private static RouteResult reachable(
                String start, String destination,
                List<String> path, int travelMinutes) {

            return new RouteResult(
                    start, destination, path, travelMinutes, true);
        }

        private static RouteResult unreachable(
                String start, String destination) {

            return new RouteResult(
                    start, destination,
                    Collections.emptyList(), -1, false);
        }

        public String getStart() {
            return start;
        }

        public String getDestination() {
            return destination;
        }

        public List<String> getPath() {
            return path;
        }

        public int getTravelMinutes() {
            return travelMinutes;
        }

        public boolean isReachable() {
            return reachable;
        }

        @Override
        public String toString() {
            if (!reachable) {
                return "No available route from "
                        + start + " to " + destination + ".";
            }

            return String.join(" -> ", path)
                    + " (" + travelMinutes + " minutes)";
        }
    }
}

