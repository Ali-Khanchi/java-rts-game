package nl.rug.oop.rts.controller.eventActionListeners;

import nl.rug.oop.rts.model.events.AddReinforcementEvent;
import nl.rug.oop.rts.model.events.AddWeaponaryEvent;
import nl.rug.oop.rts.model.events.NatDisEvent;
import nl.rug.oop.rts.model.graphStuff.Graph;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Adds an event to an edge.
 */
public class AddEventEdgeActionListener implements ActionListener {
    private final Graph graph;
    private final JComboBox<String> events;

    public AddEventEdgeActionListener(Graph graph, JComboBox<String> events) {
        this.graph = graph;
        this.events = events;
    }

    @SuppressWarnings("RedundantLabeledSwitchRuleCodeBlock")
    @Override
    public void actionPerformed(ActionEvent e) {

        JOptionPane.showOptionDialog(null, events, "Select an Event",
            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, null, null);

        String selectedEvent = (String) events.getSelectedItem();

        if (selectedEvent != null) {
            switch (selectedEvent) {
                case "Add Weaponry" -> {
                    graph.getSelectedEdge().addEvent(new AddWeaponaryEvent());
                }
                case "Add Reinforcement" -> {
                    graph.getSelectedEdge().addEvent(new AddReinforcementEvent());
                }
                case "Add Natural Disaster" -> {
                    graph.getSelectedEdge().addEvent(new NatDisEvent());
                }
            }
        }
    }
}
