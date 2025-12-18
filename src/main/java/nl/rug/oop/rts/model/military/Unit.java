package nl.rug.oop.rts.model.military;

import lombok.Getter;
import java.util.HashMap;
import java.util.Map;

/**
 * Enum for the different types of units.
 */
public enum Unit {
    MenTroop(Faction.Men, 0,"Gondor Soldier", 10),
    MenCavalry(Faction.Men, 1,"Gondor Knight",  10),
    MenArtillery(Faction.Men, 2,"Gondorian Tank", 10),
    ElvesTroop(Faction.Elves, 0,"Mirkwood Archer", 10),
    ElvesCavalry(Faction.Elves, 1,"Rivendell Lancer",  10),
    ElvesArtillery(Faction.Elves, 2,"Lorien Bazooka",  10),
    DwarvesTroop(Faction.Dwarves, 0,"Phalanx", 10),
    DwarvesCavalry(Faction.Dwarves, 1,"Dwarven Guardian",  10),
    DwarvesArtillery(Faction.Dwarves, 2,"Catapult", 10),
    MordorTroop(Faction.Mordor, 0,"Orc Pikeman", 10),
    MordorCavalry(Faction.Mordor, 1,"Mordor Stalker", 10),
    MordorArtillery(Faction.Mordor, 2,"Orc Spell Blaster", 10),
    IsengardTroop(Faction.Isengard, 0,"Uruk-hai", 10),
    IsengardCavalry(Faction.Isengard, 1,"Warg Rider",  10),
    IsengardArtillery(Faction.Isengard,2, "Dragon",  10);

    private final Faction faction;
    private final int type;
    @Getter
    private final String name;
    @Getter
    private int power;
    private static final Map<Integer, Unit> UNIT_HASH_MAP = new HashMap<>();

    static {
        for (Unit u : values()) {
            UNIT_HASH_MAP.put(u.hashUnit(), u);
        }
    }

    Unit(Faction faction, int type, String name, @SuppressWarnings("SameParameterValue") int power) {
        this.faction = faction;
        this.type = type;
        this.name = name;
        this.power = power;
    }

    public void addWeaponary(int power) {
        this.power = power;
    }

    private int hashUnit() {
        return faction.getFactionID()*Faction.values().length + type;
    }

    public static Unit troopUnit(Faction faction) {
        return UNIT_HASH_MAP.get(faction.getFactionID()*Faction.values().length); }

    /**
     * Returns the type of the unit.
     * @return type of the unit.
     */

    @SuppressWarnings("RedundantLabeledSwitchRuleCodeBlock")
    public String typeName() {
        String typeString = "";
        switch (type) {
            case 0 -> {
                typeString = "Troop";
            } case 1 -> {
                typeString = "Cavalry";
            } case 2 -> {
                typeString = "Artillery";
            }
        }
        return typeString;
    }
}
