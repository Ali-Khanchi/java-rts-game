package nl.rug.oop.rts.controller.eventActionListeners;

import nl.rug.oop.rts.model.graphStuff.Graph;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Removes an event node from the graph.
 */
public class RemoveEventNodeActionListener implements ActionListener {
    private final Graph graph;

    public RemoveEventNodeActionListener(Graph graph) {
        this.graph = graph;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        graph.getSelectedNode().removeEvent();
    }
}
