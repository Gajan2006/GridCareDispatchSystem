public class PerformanceTest {

    // Number of warm-up and measured executions.
    private static final int WARMUP_RUNS = 200;
    private static final int MEASURED_RUNS = 500;

    public static void main(String[] args) {

        // Different dataset sizes for performance comparison.
        int[] datasetSizes = {100, 500, 1000, 2000, 5000};

        System.out.println("==========================================");
        System.out.println(" GRIDCARE PERFORMANCE TEST");
        System.out.println("==========================================");

        System.out.printf("%-15s %-20s%n",
                "Locations", "Average Time (ms)");

        for (int size : datasetSizes) {

            // Create the road network before measuring the algorithm.
            RoadGraph graph = createTestGraph(size);

            DijkstraShortestPath algorithm =
                    new DijkstraShortestPath(graph);

            String start = "L0";
            String destination = "L" + (size - 1);

            // Warm-up executions to reduce JVM warm-up effects.
            for (int i = 0; i < WARMUP_RUNS; i++) {

                algorithm.findShortestPath(start, destination);
            }

            long totalTime = 0;

            // Measure the shortest-path algorithm.
            for (int i = 0; i < MEASURED_RUNS; i++) {

                long startTime = System.nanoTime();

                DijkstraShortestPath.RouteResult result =
                        algorithm.findShortestPath(start, destination);

                long endTime = System.nanoTime();

                // Check that the destination is reachable.
                if (!result.isReachable()) {

                    throw new IllegalStateException(
                            "Destination could not be reached.");
                }

                totalTime += (endTime - startTime);
            }

            // Calculate average execution time in milliseconds.
            double averageTime =
                    (totalTime / (double) MEASURED_RUNS)
                            / 1_000_000.0;

            System.out.printf("%-15d %-20.6f%n",
                    size, averageTime);
        }

        System.out.println("==========================================");
        System.out.println("Performance testing completed.");
    }

    // Creates a connected road network with different dataset sizes.
    private static RoadGraph createTestGraph(int size) {

        RoadGraph graph = new RoadGraph();

        // Create locations.
        for (int i = 0; i < size; i++) {

            graph.addLocation("L" + i);
        }

        // Add connections between locations.
        for (int i = 0; i < size - 1; i++) {

            // Connect consecutive locations.
            graph.addRoad(
                    "L" + i,
                    "L" + (i + 1),
                    4);

            // Add additional road connections.
            if (i + 2 < size) {

                graph.addRoad(
                        "L" + i,
                        "L" + (i + 2),
                        9);
            }

            if (i + 3 < size) {

                graph.addRoad(
                        "L" + i,
                        "L" + (i + 3),
                        14);
            }
        }

        return graph;
    }
}