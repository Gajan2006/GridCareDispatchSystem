public enum FaultPriority {

    HOSPITAL(1),
    WATER_PUMPING_STATION(1),
    OTHER_CRITICAL(2),
    RESIDENTIAL(3);

    private final int level;

    FaultPriority(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }
}
