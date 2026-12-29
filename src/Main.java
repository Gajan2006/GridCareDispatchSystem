import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {

        RoadGraph graph = createWattalaRoadGraph();
        DispatchManager manager = new DispatchManager(graph);

        registerSampleCrews(manager);

        System.out.println("===============================================");
        System.out.println(" GRIDCARE POWER OUTAGE REPAIR CREW DISPATCH");
        System.out.println("===============================================");

        System.out.println(
                "Wattala road model loaded. Two simulated closed roads are excluded.");

        System.out.println(
                "Sample crews C001, C002 and C003 have been registered.");

        boolean running = true;

        while (running) {

            showMenu();

            // The try-catch now includes readInt().
            // Invalid input will not terminate the program.

            try {

                int choice = readInt("Choose an option: ");

                switch (choice) {

                    case 1 -> registerFault(manager);

                    case 2 -> registerCrew(manager);

                    case 3 -> showPendingFaults(manager);

                    case 4 -> showCrews(manager);

                    case 5 -> dispatch(manager);

                    case 6 -> undoDispatch(manager);

                    case 7 -> markCrewAvailable(manager);

                    case 8 -> running = false;

                    default -> System.out.println(
                            "Invalid menu option. Choose 1 to 8.");
                }

            } catch (IllegalArgumentException | IllegalStateException ex) {

                System.out.println("ERROR: " + ex.getMessage());
            }

            System.out.println();
        }

        System.out.println("GridCare Dispatch System closed.");
    }

    // Creates the Wattala road network.
    private static RoadGraph createWattalaRoadGraph() {

        String A = "Wattala Junction";
        String B = "Hendala Junction";
        String C = "Elakanda";
        String D = "Hunupitiya";
        String E = "Kerawalapitiya";
        String F = "Matagoda";
        String G = "Nayakakanda";
        String H = "Hekitta";

        RoadGraph graph = new RoadGraph();

        for (String location : List.of(A, B, C, D, E, F, G, H)) {
            graph.addLocation(location);
        }

        // Open roads and estimated travel times.

        graph.addRoad(A, D, 6);
        graph.addRoad(B, D, 5);
        graph.addRoad(B, C, 4);
        graph.addRoad(B, E, 5);
        graph.addRoad(E, F, 4);
        graph.addRoad(F, G, 3);
        graph.addRoad(A, H, 4);
        graph.addRoad(H, F, 5);

        // Two simulated closed roads: A-B and B-F.
        // These roads are deliberately not added to the graph.

        return graph;
    }

    // Registers the initial repair crews.
    private static void registerSampleCrews(DispatchManager manager) {

        manager.registerCrew(
                new LineRepairCrew("C001", "Wattala Junction"));

        manager.registerCrew(
                new SubstationRepairCrew("C002", "Kerawalapitiya"));

        manager.registerCrew(
                new LineRepairCrew("C003", "Hekitta"));
    }

    // Displays the main menu.
    private static void showMenu() {

        System.out.println("1. Register fault report");
        System.out.println("2. Register repair crew");
        System.out.println("3. View pending faults by priority");
        System.out.println("4. View repair crews");
        System.out.println("5. Dispatch crew to highest-priority fault");
        System.out.println("6. Undo latest dispatch");
        System.out.println("7. Mark a crew as available");
        System.out.println("8. Exit");
    }

    // Registers a new electricity fault.
    private static void registerFault(DispatchManager manager) {

        System.out.println("\nAvailable locations:");

        showLocations(manager);

        String id = readText("Fault ID: ");

        String location = chooseLocation(manager);

        FaultPriority priority = choosePriority();

        String description = readText("Fault description: ");

        manager.registerFault(id, location, priority, description);

        System.out.println("Fault registered successfully.");
    }

    // Registers a new repair crew.
    private static void registerCrew(DispatchManager manager) {

        System.out.println("\nAvailable locations:");

        showLocations(manager);

        String crewId = readText("Crew ID: ");

        String location = chooseLocation(manager);

        System.out.println("1. Line repair crew");
        System.out.println("2. Substation repair crew");

        int type = readInt("Crew type: ");

        RepairCrew crew;

        if (type == 1) {

            crew = new LineRepairCrew(crewId, location);

        } else if (type == 2) {

            crew = new SubstationRepairCrew(crewId, location);

        } else {

            throw new IllegalArgumentException(
                    "Invalid crew type.");
        }

        manager.registerCrew(crew);

        System.out.println("Repair crew registered successfully.");
    }

    // Allows the user to select a fault priority.
    private static FaultPriority choosePriority() {

        System.out.println("\nFault priority:");

        System.out.println("1. Hospital");
        System.out.println("2. Water pumping station");
        System.out.println("3. Other critical infrastructure");
        System.out.println("4. Residential");

        int choice = readInt("Select priority: ");

        return switch (choice) {

            case 1 -> FaultPriority.HOSPITAL;

            case 2 -> FaultPriority.WATER_PUMPING_STATION;

            case 3 -> FaultPriority.OTHER_CRITICAL;

            case 4 -> FaultPriority.RESIDENTIAL;

            default -> throw new IllegalArgumentException(
                    "Invalid fault priority.");
        };
    }

    // Displays pending faults in priority order.
    private static void showPendingFaults(DispatchManager manager) {

        List<FaultReport> faults =
                manager.getPendingFaultsInPriorityOrder();

        if (faults.isEmpty()) {

            System.out.println("No pending fault reports.");

            return;
        }

        System.out.println(
                "\nPending faults (highest priority first):");

        for (FaultReport fault : faults) {

            System.out.println(fault);
        }
    }

    // Displays all registered repair crews.
    private static void showCrews(DispatchManager manager) {

        List<RepairCrew> crews = manager.getCrews();

        System.out.println("\nRegistered repair crews:");

        if (crews.isEmpty()) {

            System.out.println("No repair crews registered.");

            return;
        }

        for (RepairCrew crew : crews) {

            System.out.println(crew);
        }
    }

    // Assigns the nearest available crew to the highest-priority fault.
    private static void dispatch(DispatchManager manager) {

        DispatchAction action = manager.dispatchNextFault();

        System.out.println("\nDispatch completed successfully.");

        System.out.println(
                "Fault: " + action.getFault().getFaultId());

        System.out.println(
                "Priority: " + action.getFault().getPriority());

        System.out.println(
                "Assigned crew: "
                        + action.getCrew().getCrewId()
                        + " (" + action.getCrew().getCrewType() + ")");

        System.out.println(
                "Route: " + action.getRoute());

        System.out.println(
                "The assigned crew is now marked as busy.");
    }

    // Reverses the most recent dispatch operation.
    private static void undoDispatch(DispatchManager manager) {

        DispatchAction action = manager.undoLastDispatch();

        System.out.println("Latest dispatch has been undone.");

        System.out.println(
                "Fault " + action.getFault().getFaultId()
                        + " has been returned to the pending queue.");

        System.out.println(
                "Crew " + action.getCrew().getCrewId()
                        + " has been restored to its previous location "
                        + "and availability.");
    }

    // Marks a repair crew as available.
    private static void markCrewAvailable(DispatchManager manager) {

        String crewId = readText("Enter crew ID: ");

        manager.markCrewAvailable(crewId);

        System.out.println(
                "Crew " + crewId + " is now marked as available.");
    }

    // Allows the user to select a location.
    private static String chooseLocation(DispatchManager manager) {

        List<String> locations = manager.getLocations();

        int choice = readInt("Choose location number: ");

        if (choice < 1 || choice > locations.size()) {

            throw new IllegalArgumentException(
                    "Invalid location selection.");
        }

        return locations.get(choice - 1);
    }

    // Displays available locations.
    private static void showLocations(DispatchManager manager) {

        List<String> locations = manager.getLocations();

        for (int i = 0; i < locations.size(); i++) {

            System.out.println(
                    (i + 1) + ". " + locations.get(i));
        }
    }

    // Reads and validates text input.
    private static String readText(String prompt) {

        System.out.print(prompt);

        String value = INPUT.nextLine().trim();

        if (value.isEmpty()) {

            throw new IllegalArgumentException(
                    "Input cannot be empty.");
        }

        return value;
    }

    // Reads and validates whole-number input.
    private static int readInt(String prompt) {

        System.out.print(prompt);

        String value = INPUT.nextLine().trim();

        try {

            return Integer.parseInt(value);

        } catch (NumberFormatException ex) {

            throw new IllegalArgumentException(
                    "Please enter a valid whole number.");
        }
    }
}