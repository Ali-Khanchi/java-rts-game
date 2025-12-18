package nl.rug.oop.rts.model.military;

import lombok.Getter;
import lombok.Setter;
import nl.rug.oop.rts.json.JSONGenerator;
import nl.rug.oop.rts.json.JSONSaved;
import nl.rug.oop.rts.json.JSONType;
import nl.rug.oop.rts.model.graphStuff.Node;

import java.util.ArrayList;
import java.util.Collection;

/**
 * Army class.
 */
public class Army implements JSONSaved {
    private final Faction faction;
    private final Collection<ArmyUnit> units;
    @Getter
    @Setter
    private Node destinationNode;

    /**
     * Constructor for Army.
     * @param faction faction of the army.
     */

    public Army(Faction faction) {
        this.faction = faction;
        this.units = new ArrayList<>();
        addUnits();
    }

    /**
     * Adds reinforcements to the army.
     * @param reinforcement number of reinforcements.
     */

    public void  addReinforcements(int reinforcement) {
        for (ArmyUnit au : units) {
            au.addReinforcements(reinforcement);
        }
    }

    /**
     * Adds weaponry (ie more damage) to the army.
     * @param weaponary number of weaponry (Amount of power to add).
     */

    public void addWeaponary(int weaponary) {
        for (ArmyUnit au : units) {
            au.addWeaponary(weaponary);
        }
    }

    /**
     * Adds units to the army.
     */

    public void addUnits() {
        Unit troopUnit = Unit.troopUnit(faction);
        int unitCount = faction.randomNoUnits();
        units.add(new ArmyUnit(troopUnit, unitCount));
    }

    /**
     * Returns the collective power of the army.
     * @return collective power of the army.
     */

    public int armyPower() {
        int power = 0;
        for (ArmyUnit au : units) {
            power += au.collectivePower();
        }
        return power;
    }

    /**
     * Function that applies damage to a army.
     * @param lost amount of damage to apply.
     */

    public void armyDamaged(double lost) {
        for (ArmyUnit au : units) {
            au.unitsDamaged(lost);
        }
    }

    public int getTeamNo() {
        return faction.getTeamNo();
    }

    public String getTexture() {
        return faction.getTexture();
    }

    @Override
    public String jsonSave(int depth) {
        JSONGenerator jg = new JSONGenerator();
        jg.appendPair("Faction", faction.name(), depth, JSONType.STRING);
        jg.appendPair("Team No", String.valueOf(getTeamNo()), depth, JSONType.NUMBER);
        jg.appendPair("Units", new JSONGenerator().savedObject(units, depth), depth, JSONType.ARRAY);
        return jg.getJson();
    }
}
