package nl.rug.oop.rts.controller.renamingActionListeners;

import nl.rug.oop.rts.model.graphStuff.Graph;
import nl.rug.oop.rts.model.graphStuff.Node;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Handles renaming nodes.
 */
public class RenameNodeActionListener implements ActionListener {
    private final JTextField jft;
    private final Graph graph;

    public RenameNodeActionListener(JTextField jft, Graph graph) {
        this.jft = jft;
        this.graph = graph;
    }

    /**
     * Invoked when an action occurs.
     *
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Node selectedNode = graph.getSelectedNode();
        selectedNode.setNameNode(jft.getText());
    }
}
