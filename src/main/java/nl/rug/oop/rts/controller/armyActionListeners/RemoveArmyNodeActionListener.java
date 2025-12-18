package nl.rug.oop.rts.controller.armyActionListeners;

import nl.rug.oop.rts.model.graphStuff.Graph;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Removes an army node from the graph.
 */
public class RemoveArmyNodeActionListener implements ActionListener {
    private final Graph graph;

    public RemoveArmyNodeActionListener(Graph graph) {
        this.graph = graph;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        graph.removeArmy();
    }

}
