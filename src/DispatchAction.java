public class DispatchAction {
    private final FaultReport fault;
    private final RepairCrew crew;
    private final String previousCrewLocation;
    private final boolean previousAvailability;
    private final DijkstraShortestPath.RouteResult route;

    public DispatchAction(FaultReport fault, RepairCrew crew,
                          String previousCrewLocation,
                          boolean previousAvailability,
                          DijkstraShortestPath.RouteResult route) {
        this.fault = fault;
        this.crew = crew;
        this.previousCrewLocation = previousCrewLocation;
        this.previousAvailability = previousAvailability;
        this.route = route;
    }

    public FaultReport getFault() {
        return fault;
    }

    public RepairCrew getCrew() {
        return crew;
    }

    public String getPreviousCrewLocation() {
        return previousCrewLocation;
    }

    public boolean wasPreviouslyAvailable() {
        return previousAvailability;
    }

    public DijkstraShortestPath.RouteResult getRoute() {
        return route;
    }

    @Override
    public String toString() {
        return "Dispatch " + fault.getFaultId()
                + " to crew " + crew.getCrewId()
                + " via " + route;
    }
}