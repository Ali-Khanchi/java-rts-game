package nl.rug.oop.rts.view.gamePanel;

import nl.rug.oop.rts.controller.GraphClicked;
import nl.rug.oop.rts.controller.GraphListener;
import nl.rug.oop.rts.model.graphStuff.Edge;
import nl.rug.oop.rts.model.graphStuff.Graph;
import nl.rug.oop.rts.model.graphStuff.Node;
import nl.rug.oop.rts.util.TextureLoader;
import javax.swing.*;
import java.awt.*;

/**
 * Game panel.
 */
public class GamePanel extends JLayeredPane implements GraphListener {
    private final JLabel edgeLabel;
    private final JLabel nodeLabel;
    private final Graph graph;

    /**
     * Initialise panel where game will mainly take place.
     * @param graph graph used in game.
     */
    public GamePanel(Graph graph) {
        this.graph = graph;
        GraphClicked graphClicked = new GraphClicked(this, graph);
        addMouseListener(graphClicked);
        addMouseMotionListener(graphClicked);
        super.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        super.setMinimumSize(new Dimension(300, 300));
        super.setMaximumSize(new Dimension(300, 300));
        gbc.gridx = 0;
        gbc.gridy = 0;
        edgeLabel = new JLabel("Edges: " + graph.getEdgeMap().size());
        edgeLabel.setForeground(Color.BLACK);
        gbc.gridy++;
        add(edgeLabel);
        nodeLabel = new JLabel("Nodes: " + graph.getNodeMap().size());
        nodeLabel.setForeground(Color.BLACK);
        gbc.gridy++;
        add(nodeLabel, gbc);
        super.setPreferredSize(new Dimension(300, 300));
        super.setBackground(Color.BLUE);
    }

    public void drawBackground(Graphics g) {
        g.drawImage(TextureLoader.getInstance().getTexture("custom2", getWidth() , getHeight()), 0, 0, null);
    }

    /**
     * Updates the graph.
     */

    @Override
    public void graphUpdated() {
        nodeLabel.setText("Nodes: " + graph.getNodeMap().size());
        edgeLabel.setText("Edges: " + graph.getEdgeMap().size());
        repaint();
    }

    /**
     * draws all nodes in the graph on the panel.
     * @param g graphics used to paint on component
     */

    public void drawGraph(Graphics g) {
        drawBackground(g);
        drawEdges(g);
        drawNodes(g);
    }

    /**
     * Draws all edges in the graph on the panel.
     * @param g graphics used to paint on component
     */

    @SuppressWarnings("CodeBlock2Expr")
    public void drawNodes(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        int selectedNodeId = graph.getSelectedNodeId();
        int edgePivotId = graph.getEdgePivotId();
        graph.getNodeMap().forEach((id, node) -> {
            paintNode(g, g2d, selectedNodeId, edgePivotId, id, node);
        });
    }

    private void paintNode(Graphics g, Graphics2D g2d, int selectedNodeId, int edgePivotId, Integer id, Node node) {
        if(id == edgePivotId) {
            if(node.getArmies().size() > 0) {
                drawTexturedNode(g, node, "node3");
            } else {
                drawTexturedNode(g, node, "node3");
            }
        } else if(id == selectedNodeId) {
            if(node.getArmies().size() > 0) {
                drawTexturedNode(g, node, "node4");
            } else {
                drawTexturedNode(g, node, "node4");
            }
        } else if(node.getArmies().size() > 0) {
            drawTexturedNode(g, node, "node1");
        } else {
            NodeView rectangle = new NodeView(node.getX(), node.getY());
            rectangle.drawNode(g2d);
        }
    }

    /**
     * Draws all edges in the graph on the panel.
     * @param g graphics used to paint on component
     */

    public void drawEdges(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        int selectedEdgeId = graph.getSelectedEdgeId();
        graph.getEdgeMap().forEach((id, edge) -> paintEdges(g, g2d, selectedEdgeId, id, edge));
    }

    private void paintEdges(Graphics g, Graphics2D g2d, int selectedEdgeId, Integer id, Edge edge) {
        if(edge.getArmies().size() < 1) {
            if (id == selectedEdgeId) {
                drawSelectedEdge(g);
            } else {
                EdgeView line = new EdgeView(edge.getNode1(), edge.getNode2());
                line.drawEdge(g2d);
            }
        } else {
            if (id == selectedEdgeId) {
                drawSelectedEdge(g);
            } else {
                EdgeView line = new EdgeView(edge.getNode1(), edge.getNode2(), "factionMen");
                line.drawEdge(g2d);
            }
        }
    }

    /**
     * Draws the selected node in a new skin.
     * @param g graphics.
     * @param node node to be given unique texture.
     * @param texture texture to be given.
     */
    public void drawTexturedNode(Graphics g, Node node, String texture) {
        Graphics2D g2d = (Graphics2D) g;
        NodeView rectangle = new NodeView(texture, node);
        rectangle.drawNode(g2d);
    }

    /**
     * draws the selected edge with unique highlight.
     * @param g graphics used to draw on component.
     */
    public void drawSelectedEdge(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(Color.RED);
        g2d.setStroke(new BasicStroke(5));
        Edge selectedEdge = graph.getSelectedEdge();
        EdgeView line = new EdgeView(selectedEdge.getNode1(), selectedEdge.getNode2());
        line.drawSelected(g2d);
    }

    /**
     * Draws nodes and edges in graph onto panel.
     * @param g the <code>Graphics</code> object to protect
     */
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGraph(g);
        this.requestFocusInWindow();
    }
}
