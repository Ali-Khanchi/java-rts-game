package nl.rug.oop.rts.model.events;

import nl.rug.oop.rts.json.JSONGenerator;
import nl.rug.oop.rts.json.JSONSaved;
import nl.rug.oop.rts.json.JSONType;
import nl.rug.oop.rts.model.military.Army;

/**
 * Creates an event that adds reinforcements to the army.
 */
public class Event implements JSONSaved {
    private final String eventName;
    private final String eventDescription;

    public Event(String eventName, String eventDescription) {
        this.eventName = eventName;
        this.eventDescription = eventDescription;
    }

    public void applyEvent(Army army) {}

    @Override
    public String jsonSave(int depth) {
        JSONGenerator jg = new JSONGenerator();
        jg.appendPair("Event", eventName, depth, JSONType.STRING);
        jg.appendPair("Description", eventDescription, depth, JSONType.STRING);
        return jg.getJson();
    }
}
