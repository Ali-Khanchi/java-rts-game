package nl.rug.oop.rts.controller.graphActionListeners;

import nl.rug.oop.rts.model.graphStuff.Graph;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Action listener on remove node button removes node from graph and panel.
 */
public class RemoveNodeActionListener implements ActionListener {
    private final Graph graph;

    public RemoveNodeActionListener(Graph graph) {
        this.graph = graph;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        graph.removeNode();
    }
}
