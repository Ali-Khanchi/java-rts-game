package nl.rug.oop.rts.view.mainFrame;

import nl.rug.oop.rts.controller.*;
import nl.rug.oop.rts.controller.graphActionListeners.AddEdgeActionListener;
import nl.rug.oop.rts.controller.graphActionListeners.AddNodeActionListener;
import nl.rug.oop.rts.controller.graphActionListeners.RemoveEdgeActionListener;
import nl.rug.oop.rts.controller.graphActionListeners.RemoveNodeActionListener;
import nl.rug.oop.rts.model.graphStuff.Edge;
import nl.rug.oop.rts.model.graphStuff.Graph;
import nl.rug.oop.rts.model.graphStuff.Node;
import javax.swing.*;
import java.awt.*;

/**
 * Top menu.
 */
public class TopMenu extends Container implements NodeInteractedListener, EdgeInteractedListener {
    private final JButton addNode;
    private final JButton removeSelectedNode;
    private final JButton addEdge;
    private final JButton removeEdge;

    /**
     * Initialises container that will act as top menu of game.
     * @param graph graph of nodes and edges
     */
    public TopMenu(Graph graph) {
        super.setPreferredSize(new Dimension(500, 50));

        super.setLayout(new FlowLayout());
        super.setBackground(Color.GREEN);
        addNode = new JButton("Add Location");
        addNode.addActionListener(new AddNodeActionListener(graph));

        removeSelectedNode = new JButton("Remove Location");
        removeSelectedNode.addActionListener((new RemoveNodeActionListener(graph)));
        removeSelectedNode.setEnabled(false);

        addEdge = new JButton("Add Road");
        addEdge.addActionListener(new AddEdgeActionListener(graph));
        addEdge.setEnabled(false);

        removeEdge = new JButton("Remove Road");
        removeEdge.addActionListener(new RemoveEdgeActionListener(graph));
        removeEdge.setEnabled(false);

        JButton simulateButton = new JButton("Simulate");
        simulateButton.addActionListener(new SimulateActionListener(graph));

        JButton resetButton = new JButton("Reset Map");
        resetButton.addActionListener(new ResetGraphActionListener(graph));

        JButton saveAsJSON = new JButton("Save JSON");
        saveAsJSON.addActionListener(new JSONSaveActionListener(graph));

        super.add(addNode);
        super.add(removeSelectedNode);
        super.add(addEdge);
        super.add(removeEdge);
        super.add(simulateButton);
        super.add(resetButton);
        super.add(saveAsJSON);
    }

    @Override
    public void nodeSelected(Node node) {
        addNode.setEnabled(false);
        addEdge.setEnabled(true);
        removeSelectedNode.setEnabled(true);
    }

    @Override
    public void nodeDeselected() {
        addNode.setEnabled(true);
        removeSelectedNode.setEnabled(false);
        addEdge.setEnabled(false);
    }

    @Override
    public void edgeSelected(Edge edge) {
        addEdge.setEnabled(false);
        removeEdge.setEnabled(true);
    }

    @Override
    public void edgeDeselected() {
        removeEdge.setEnabled(false);
    }
}
