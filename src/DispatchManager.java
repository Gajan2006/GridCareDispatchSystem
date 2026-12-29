import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class DispatchManager {
    private final RoadGraph graph;
    private final DijkstraShortestPath routeFinder;
    private final PriorityQueue<FaultReport> pendingFaults;

    private final Map<String, RepairCrew> crews =
            new LinkedHashMap<>();

    private final Set<String> registeredFaultIds =
            new HashSet<>();

    private final Deque<DispatchAction> undoStack =
            new ArrayDeque<>();

    private long nextArrivalOrder = 1;

    public DispatchManager(RoadGraph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Road graph is required.");
        }

        this.graph = graph;
        this.routeFinder = new DijkstraShortestPath(graph);

        this.pendingFaults = new PriorityQueue<>(
                Comparator.comparingInt(
                                (FaultReport fault) ->
                                        fault.getPriority().getLevel())
                        .thenComparingLong(FaultReport::getArrivalOrder));
    }

    public void registerFault(String faultId, String location,
                              FaultPriority priority, String description) {

        if (!graph.containsLocation(location)) {
            throw new IllegalArgumentException(
                    "Unknown fault location: " + location);
        }

        if (faultId == null || faultId.isBlank()) {
            throw new IllegalArgumentException(
                    "Fault ID cannot be empty.");
        }

        if (registeredFaultIds.contains(faultId.trim())) {
            throw new IllegalArgumentException(
                    "Duplicate fault ID: " + faultId);
        }

        FaultReport fault = new FaultReport(
                faultId, location, priority, description,
                nextArrivalOrder++);

        pendingFaults.add(fault);
        registeredFaultIds.add(fault.getFaultId());
    }

    public void registerCrew(RepairCrew crew) {
        if (crew == null) {
            throw new IllegalArgumentException("Crew is required.");
        }

        if (!graph.containsLocation(crew.getCurrentLocation())) {
            throw new IllegalArgumentException(
                    "Unknown crew location: "
                            + crew.getCurrentLocation());
        }

        if (crews.containsKey(crew.getCrewId())) {
            throw new IllegalArgumentException(
                    "Duplicate crew ID: " + crew.getCrewId());
        }

        crews.put(crew.getCrewId(), crew);
    }

    public DispatchAction dispatchNextFault() {
        if (pendingFaults.isEmpty()) {
            throw new IllegalStateException(
                    "There are no pending fault reports.");
        }

        // Peek first. Do not remove the fault until a
        // reachable available crew is found.
        FaultReport fault = pendingFaults.peek();

        RepairCrew selectedCrew = null;
        DijkstraShortestPath.RouteResult selectedRoute = null;

        for (RepairCrew crew : crews.values()) {
            if (!crew.isAvailable()) {
                continue;
            }

            DijkstraShortestPath.RouteResult route =
                    routeFinder.findShortestPath(
                            crew.getCurrentLocation(),
                            fault.getLocation());

            if (!route.isReachable()) {
                continue;
            }

            if (selectedCrew == null
                    || route.getTravelMinutes()
                    < selectedRoute.getTravelMinutes()
                    || (route.getTravelMinutes()
                    == selectedRoute.getTravelMinutes()
                    && crew.getCrewId().compareTo(
                    selectedCrew.getCrewId()) < 0)) {

                selectedCrew = crew;
                selectedRoute = route;
            }
        }

        if (selectedCrew == null) {
            boolean anyAvailable = crews.values()
                    .stream()
                    .anyMatch(RepairCrew::isAvailable);

            if (!anyAvailable) {
                throw new IllegalStateException(
                        "No repair crew is currently available. "
                                + "Fault remains pending.");
            }

            throw new IllegalStateException(
                    "No available crew can reach this fault. "
                            + "Fault remains pending.");
        }

        pendingFaults.poll();

        String previousLocation =
                selectedCrew.getCurrentLocation();

        boolean previousAvailability =
                selectedCrew.isAvailable();

        DispatchAction action = new DispatchAction(
                fault,
                selectedCrew,
                previousLocation,
                previousAvailability,
                selectedRoute);

        undoStack.push(action);

        selectedCrew.setAvailable(false);
        selectedCrew.setCurrentLocation(fault.getLocation());

        return action;
    }

    public DispatchAction undoLastDispatch() {
        if (undoStack.isEmpty()) {
            throw new IllegalStateException(
                    "There is no dispatch action to undo.");
        }

        DispatchAction action = undoStack.pop();

        RepairCrew crew = action.getCrew();

        crew.setCurrentLocation(
                action.getPreviousCrewLocation());

        crew.setAvailable(
                action.wasPreviouslyAvailable());

        pendingFaults.add(action.getFault());

        return action;
    }

    public void markCrewAvailable(String crewId) {
        RepairCrew crew = crews.get(crewId);

        if (crew == null) {
            throw new IllegalArgumentException(
                    "Unknown crew ID: " + crewId);
        }

        crew.setAvailable(true);
    }

    public List<FaultReport> getPendingFaultsInPriorityOrder() {
        PriorityQueue<FaultReport> copy =
                new PriorityQueue<>(pendingFaults);

        List<FaultReport> result = new ArrayList<>();

        while (!copy.isEmpty()) {
            result.add(copy.poll());
        }

        return result;
    }

    public List<RepairCrew> getCrews() {
        return new ArrayList<>(crews.values());
    }

    public List<String> getLocations() {
        return new ArrayList<>(graph.getLocations());
    }

    public int getPendingFaultCount() {
        return pendingFaults.size();
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }
}