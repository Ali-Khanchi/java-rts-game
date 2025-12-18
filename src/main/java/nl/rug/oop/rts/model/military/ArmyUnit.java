package nl.rug.oop.rts.model.military;

import nl.rug.oop.rts.json.JSONGenerator;
import nl.rug.oop.rts.json.JSONSaved;
import nl.rug.oop.rts.json.JSONType;

/**
 * ArmyUnit class.
 */
public class ArmyUnit implements JSONSaved {
    private final Unit unit;
    private int count;

    public ArmyUnit(Unit unit, int count) {
        this.unit = unit;
        this.count = count;
    }

    public void unitsDamaged(double fractionLost) {
        count = Math.max(count - (int) Math.ceil(count * fractionLost), 10);
    }

    public void addReinforcements(int reinforcement) {
        count += reinforcement;
    }

    public void addWeaponary(int weaponary) {
        unit.addWeaponary(weaponary);
    }

    public int collectivePower() {
        return unit.getPower()*count;
    }

    @Override
    public String jsonSave(int depth) {
        JSONGenerator jg = new JSONGenerator();
        jg.appendPair("Name", unit.getName(), depth, JSONType.STRING);
        jg.appendPair("Type", unit.typeName(), depth, JSONType.STRING);
        jg.appendPair("Power", String.valueOf(unit.getPower()), depth, JSONType.NUMBER);
        jg.appendPair("Unit Count", String.valueOf(count), depth, JSONType.NUMBER);
        return jg.getJson();
    }
}
