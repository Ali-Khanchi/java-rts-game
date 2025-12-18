package nl.rug.oop.rts.model.events;

import nl.rug.oop.rts.model.military.Army;
import java.util.Random;

/**
 * Creates an event that adds reinforcements to the army.
 */
public class NatDisEvent extends Event{
    private final int severity;

    /**
     * Constructor for a natural disaster event.
     */

    public NatDisEvent() {
        super("Natural Disaster", "Natural disaster occurs, lose units");
        Random random = new Random();
        this.severity = random.nextInt(40);
    }

    @Override
    public void applyEvent(Army army) {
        army.armyDamaged((severity/100.0));
    }
}
