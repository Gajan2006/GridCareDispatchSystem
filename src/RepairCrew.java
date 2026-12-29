public class RepairCrew {
    private final String crewId;
    private String currentLocation;
    private boolean available;

    public RepairCrew(String crewId, String currentLocation) {
        if (crewId == null || crewId.isBlank()) {
            throw new IllegalArgumentException("Crew ID cannot be empty.");
        }

        if (currentLocation == null || currentLocation.isBlank()) {
            throw new IllegalArgumentException("Crew location cannot be empty.");
        }

        this.crewId = crewId.trim();
        this.currentLocation = currentLocation.trim();
        this.available = true;
    }

    public String getCrewId() {
        return crewId;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setCurrentLocation(String currentLocation) {
        if (currentLocation == null || currentLocation.isBlank()) {
            throw new IllegalArgumentException("Crew location cannot be empty.");
        }

        this.currentLocation = currentLocation.trim();
    }

    public String getCrewType() {
        return "General Repair Crew";
    }

    @Override
    public String toString() {
        return crewId + " | " + getCrewType() + " | " + currentLocation
                + " | " + (available ? "Available" : "Busy");
    }
}