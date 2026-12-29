public class FaultReport {

    private final String faultId;
    private final String location;
    private final FaultPriority priority;
    private final String description;
    private final long arrivalOrder;

    public FaultReport(String faultId, String location,
                       FaultPriority priority,
                       String description,
                       long arrivalOrder) {

        if (faultId == null || faultId.isBlank()) {
            throw new IllegalArgumentException("Invalid fault ID.");
        }

        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Invalid location.");
        }

        if (priority == null) {
            throw new IllegalArgumentException("Priority is required.");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description is required.");
        }

        if (arrivalOrder < 0) {
            throw new IllegalArgumentException("Invalid arrival order.");
        }

        this.faultId = faultId;
        this.location = location;
        this.priority = priority;
        this.description = description;
        this.arrivalOrder = arrivalOrder;
    }

    public String getFaultId() {
        return faultId;
    }

    public String getLocation() {
        return location;
    }

    public FaultPriority getPriority() {
        return priority;
    }

    public String getDescription() {
        return description;
    }

    public long getArrivalOrder() {
        return arrivalOrder;
    }

    @Override
    public String toString() {
        return "Fault ID: " + faultId
                + ", Location: " + location
                + ", Priority: " + priority
                + ", Description: " + description;
    }
}

