package nl.rug.oop.rts.model.events;

import nl.rug.oop.rts.model.military.Army;
import java.util.Random;

/**
 * Creates an event that adds reinforcements to the army.
 */
public class AddReinforcementEvent extends Event{
    private final int reinforcement;

    /**
     * Constructor for AddReinforcementEvent.
     */

    public AddReinforcementEvent() {
        super("Add Reinforcement", "Adds reinforcements to the army");
        Random random = new Random();
        reinforcement = random.nextInt(41) + 10;
    }

    @Override
    public void applyEvent(Army army) {
        army.addReinforcements(reinforcement);
    }
}
