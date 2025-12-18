package nl.rug.oop.rts.controller.renamingActionListeners;

import nl.rug.oop.rts.model.graphStuff.Edge;
import nl.rug.oop.rts.model.graphStuff.Graph;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * rename button in option menu for edges renames an edge to text in JTextField.
 */
public class RenameEdgeActionListener implements ActionListener {
    private final JTextField jft;
    private final Graph graph;

    public RenameEdgeActionListener(JTextField jft, Graph graph) {
        this.jft = jft;
        this.graph = graph;
    }

    /**
     * Invoked when a rename button pressed.
     *
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Edge selectedEdge = graph.getSelectedEdge();
        selectedEdge.setName(jft.getText());
    }
}
