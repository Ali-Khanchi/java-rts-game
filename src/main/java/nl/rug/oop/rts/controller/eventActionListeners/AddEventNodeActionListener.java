package nl.rug.oop.rts.controller.eventActionListeners;

import nl.rug.oop.rts.model.events.AddReinforcementEvent;
import nl.rug.oop.rts.model.events.AddWeaponaryEvent;
import nl.rug.oop.rts.model.events.NatDisEvent;
import nl.rug.oop.rts.model.graphStuff.Graph;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Adds an event to a node.
 */
public class AddEventNodeActionListener implements ActionListener {
    private final Graph graph;
    private final JComboBox<String> events;

    public AddEventNodeActionListener(Graph graph, JComboBox<String> events) {
        this.graph = graph;
        this.events = events;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showOptionDialog(null, events, "Select an Event",
            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, null, null);

        String selectedEvent = (String) events.getSelectedItem();

        assert selectedEvent != null;
        switch (selectedEvent) {
            case "Add Weaponry" -> graph.getSelectedNode().addEvent(new AddWeaponaryEvent());
            case "Add Reinforcement" -> graph.getSelectedNode().addEvent(new AddReinforcementEvent());
            case "Add Natural Disaster" -> graph.getSelectedNode().addEvent(new NatDisEvent());
        }
    }
}
