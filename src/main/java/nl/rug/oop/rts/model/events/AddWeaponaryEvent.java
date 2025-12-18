package nl.rug.oop.rts.model.events;

import nl.rug.oop.rts.model.military.Army;
import java.util.Random;

/**
 * Creates an event that adds weaponry to the army.
 */
public class AddWeaponaryEvent extends Event {
    private final int weaponary;

    /**
     * Constructor for AddWeaponaryEvent.
     */
    public AddWeaponaryEvent() {
        super("Add Weaponry", "Adds weaponry to the army");
        Random random = new Random();
        this.weaponary = random.nextInt(10) + 1;
    }

    @Override
    public void applyEvent(Army army) {
        army.addWeaponary(weaponary);
    }
}
