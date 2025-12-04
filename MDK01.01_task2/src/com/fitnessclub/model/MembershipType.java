public enum MembershipType {
    SINGLE("Разовый", true, true, false, 8, 22),
    DAY("Дневной", true, false, true, 8, 16),
    FULL("Полный", true, true, true, 8, 22);

    private final String name;
    private final boolean gymAccess;
    private final boolean poolAccess;
    private final boolean groupClassAccess;
    private final int startHour;
    private final int endHour;

    MembershipType(String name, boolean gymAccess, boolean poolAccess,
                   boolean groupClassAccess, int startHour, int endHour) {
        this.name = name;
        this.gymAccess = gymAccess;
        this.poolAccess = poolAccess;
        this.groupClassAccess = groupClassAccess;
        this.startHour = startHour;
        this.endHour = endHour;
    }

    // Геттеры
    public String getName() { return name; }
    public boolean hasGymAccess() { return gymAccess; }
    public boolean hasPoolAccess() { return poolAccess; }
    public boolean hasGroupClassAccess() { return groupClassAccess; }
    public int getStartHour() { return startHour; }
    public int getEndHour() { return endHour; }
}