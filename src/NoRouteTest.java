public class NoRouteTest {

    public static void main(String[] args) {

        // Create a separate test road network.
        RoadGraph testGraph = new RoadGraph();

        testGraph.addLocation("Crew Base");
        testGraph.addLocation("Isolated Fault Location");

        // No road connects these two locations.
        // This represents a situation where available roads are closed.

        DispatchManager manager = new DispatchManager(testGraph);

        // Register one available crew.
        manager.registerCrew(
                new LineRepairCrew("TEST-C1", "Crew Base"));

        // Register a hospital fault at the isolated location.
        manager.registerFault(
                "TEST-F1",
                "Isolated Fault Location",
                FaultPriority.HOSPITAL,
                "No available route test");

        try {

            manager.dispatchNextFault();

            System.out.println("TEST FAILED: A route was unexpectedly found.");

        } catch (IllegalStateException ex) {

            System.out.println("EXPECTED ERROR: " + ex.getMessage());

            System.out.println(
                    "Pending faults remaining: "
                            + manager.getPendingFaultCount());
        }
    }
}