public class SubstationRepairCrew extends RepairCrew {

    public SubstationRepairCrew(String crewId, String currentLocation) {
        super(crewId, currentLocation);
    }

    public String getCrewType() {
        return "Substation Repair Crew";
    }
}

