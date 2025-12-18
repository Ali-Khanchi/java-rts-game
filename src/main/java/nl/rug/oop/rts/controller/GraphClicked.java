package nl.rug.oop.rts.controller;

import nl.rug.oop.rts.model.graphStuff.Graph;
import nl.rug.oop.rts.model.graphStuff.Node;
import nl.rug.oop.rts.view.gamePanel.GamePanel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Handles mouse clicks on the graph.
 */
public class GraphClicked extends MouseAdapter {
    private final GamePanel panel;
    private final Graph graph;
    private int xOffset;
    private int yOffset;
    private boolean draggable;

    /**
     * Constructor for GraphClicked.
     * @param panel GamePanel that will be clicked on.
     * @param graph Graph to be checked for clicks.
     */

    public GraphClicked(GamePanel panel, Graph graph) {
        this.panel = panel;
        this.graph = graph;
        this.draggable = false;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        graph.graphClicked(e.getX(), e.getY());
    }

    @Override
    public void mousePressed(MouseEvent e) {
        graph.graphClicked(e.getX(), e.getY());
        Node selectedNode = graph.getSelectedNode();
        if (selectedNode != null) {
            xOffset = e.getX() - selectedNode.getX();
            yOffset = e.getY() - selectedNode.getY();
            draggable = true;
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        draggable = false;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (draggable) {
            super.mouseDragged(e);
            Node selectedNode = graph.getSelectedNode();
            int x = e.getX();
            int y = e.getY();
            x = Math.max(x, xOffset);
            y = Math.max(y, yOffset);
            x = Math.min(x, panel.getWidth() + xOffset - selectedNode.getWidth());
            y = Math.min(y, panel.getHeight() + yOffset - selectedNode.getHeight());
            graph.nodeMoved(selectedNode, x - xOffset, y - yOffset);
        }
    }
}
