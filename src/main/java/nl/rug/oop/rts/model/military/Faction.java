package nl.rug.oop.rts.model.military;

import lombok.Getter;

/**
 * Faction enum.
 */
public enum Faction {
    Men(1, 1, "factionMen", 10, 30),
    Elves(2, 1, "factionElves", 8, 24),
    Dwarves(3, 1, "factionDwarves", 30, 90),
    Mordor(4, 2, "factionMordor", 5, 15),
    Isengard(5, 2, "factionIsengard", 8, 24);

    @Getter
    private final int factionID;
    @Getter
    private final String texture;
    @Getter
    private final int teamNo;
    private final int minRange;
    private final int maxRange;

    Faction(int factionID, int teamNo, String texture, int minRange, int maxRange) {
        this.factionID = factionID;
        this.teamNo = teamNo;
        this.texture = texture;
        this.minRange = minRange;
        this.maxRange = maxRange;
    }

    public int randomNoUnits() {
        return (int)(Math.random()*(maxRange - minRange + 1) + minRange);
    }
}
