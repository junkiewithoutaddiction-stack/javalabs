package the_newest_scrolls;

public enum CharClass {
    WARRIOR("Warrior", 150, 20, false),
    ROGUE  ("Rogue",   100, 40, false),
    MAGE   ("Mage",     80, 150, true);
    private final String displayName;
    private final int baseHealth;
    private final int baseEnergy;
    private final boolean isMagic;
    CharClass(String displayName, int baseHealth, int baseEnergy, boolean isMagic) {
        this.displayName = displayName;
        this.baseHealth = baseHealth;
        this.baseEnergy = baseEnergy;
        this.isMagic = isMagic;
    }
    public boolean isMagic() {
        return isMagic;
    }
    public String getinfo() {
        final String INFM = "Class: %s | HP: %d | Energy/Mana: %d | Magic: %b";
        return String.format(INFM, displayName, baseHealth, baseEnergy, isMagic);
    }
}