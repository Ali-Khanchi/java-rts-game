package nl.rug.oop.rts.controller.graphActionListeners;

import nl.rug.oop.rts.model.graphStuff.Graph;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * action listener on remove edge button.
 */

public class RemoveEdgeActionListener implements ActionListener {
    private final Graph graph;

    public RemoveEdgeActionListener(Graph graph) {
        this.graph = graph;
    }

    /**
     * Invoked when remove edge button is used by user.
     * @param e the event to be processed
     */

    @Override
    public void actionPerformed(ActionEvent e) {
        graph.removeEdge();
    }
}
