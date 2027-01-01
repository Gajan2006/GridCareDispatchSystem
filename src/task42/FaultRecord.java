
package task42;

public class FaultRecord {

    private final String faultID;
    private final String location;
    private final String description;

    public FaultRecord(String faultID, String location, String description) {
        if (faultID == null || faultID.isBlank()) {
            throw new IllegalArgumentException("Fault ID cannot be empty.");
        }

        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Location cannot be empty.");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }

        this.faultID = faultID;
        this.location = location;
        this.description = description;
    }

    public String getFaultID() {
        return faultID;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return faultID + " | " + location + " | " + description;
    }
}
