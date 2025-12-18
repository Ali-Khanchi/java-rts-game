package nl.rug.oop.rts.model.graphStuff;

import lombok.Getter;
import nl.rug.oop.rts.controller.BattleOccuredListener;
import nl.rug.oop.rts.json.JSONGenerator;
import nl.rug.oop.rts.json.JSONSaved;
import nl.rug.oop.rts.json.JSONType;
import nl.rug.oop.rts.controller.EdgeInteractedListener;
import nl.rug.oop.rts.controller.GraphListener;
import nl.rug.oop.rts.controller.NodeInteractedListener;
import nl.rug.oop.rts.model.military.Army;
import nl.rug.oop.rts.model.military.Faction;
import nl.rug.oop.rts.model.simulation.Simulation;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Graph class.
 */
public class Graph implements JSONSaved {
    @Getter
    private final Map<Integer, Node> nodeMap;
    @Getter
    private final Map<Integer, Edge> edgeMap;
    @Getter
    private int selectedNodeId;
    @Getter
    private int selectedEdgeId;
    @Getter
    private int edgePivotId;
    private final Simulation sim;
    private final Collection<GraphListener> graphInteractedListeners;
    private final Collection<NodeInteractedListener> nodeInteractedListeners;
    private final Collection<EdgeInteractedListener> edgeInteractedListeners;
    private final Collection<BattleOccuredListener> battleOccuredListeners;

    /**
     * Constructor for Graph.
     */
    public Graph() {
        this.nodeMap = new HashMap<>();
        this.edgeMap = new HashMap<>();
        graphInteractedListeners = new ArrayList<>();
        nodeInteractedListeners = new ArrayList<>();
        edgeInteractedListeners = new ArrayList<>();
        battleOccuredListeners = new ArrayList<>();
        selectedNodeId = -1;
        edgePivotId = -1;
        selectedEdgeId = -1;
        sim = new Simulation(this);
    }

    /**
     * Handles clicks on the graph.
     * @param c1 x coordinate of the click.
     * @param c2 y coordinate of the click.
     */
    public void graphClicked(int c1, int c2) {
        if (selectedNodeId != -1) {
            selectedNodeId = -1;
            onNodeDeselect();
        } else if (selectedEdgeId != -1) {
            selectedEdgeId = -1;
            onEdgeDeselect();
        }

        nodeClicked(c1, c2);
        if (selectedNodeId == -1) {
            edgeClicked(c1, c2);
        }
        graphModified();
    }

    /**
     * Handles a node being clicked on the graph, selects top-most node.
     * @param c1 x coordinate of the click.
     * @param c2 y coordinate of the click.
     */
    public void nodeClicked(int c1, int c2) {
        AtomicInteger clickedId = new AtomicInteger(-1);
        nodeMap.forEach((id, node) -> {
            if (node.inBound(c1, c2)) {
                clickedId.set(id);
            }
        });

        selectedNodeId = clickedId.get();
        if (selectedNodeId != -1) {
            if (!addEdgeIfPossible()) {
                onNodeSelect(selectedNodeId);
            }
        }
    }

    public void nodeMoved(Node node, int x, int y) {
        node.move(x, y);
        graphModified();
    }

    /**
     * Adds a node to the graph.
     * @param node the node to be added to graph
     */
    public void addNode(Node node) {
        nodeMap.put(node.getId(), node);
        graphModified();
        selectedNodeId = node.getId();
        onNodeSelect(selectedNodeId);
    }

    /**
     * Adds a node in a random position to the graph with a default texture and set size.
     */
    public void addNode() {
        addNode(new Node((int)(Math.random() * (200 + 1) + 0)  , (int)(Math.random() * (200 + 1) + 0)));
    }

    /**
     * Removes a node from the graph and notifies listeners to make this aware.
     * @param node the node to be removed
     */
    public void removeNode(Node node) {
        node.removeEdgesFromGraph(this);
        nodeMap.remove(node.getId());
        graphModified();
    }

    public void removeNode() {
        removeNode(nodeMap.get(selectedNodeId));
    }

    public void edgePivot() {
        edgePivotId = selectedNodeId;
        graphModified();
    }

    /**
     * Handles an edge being clicked on the graph.
     * @param c1 x coordinate of the click.
     * @param c2 y coordinate of the click.
     */
    public void edgeClicked(int c1, int c2) {
        selectedEdgeId = -1;
        int clicked;
        if (edgeMap.size() > 0) {
            Map.Entry<Integer, Edge> min = Collections.min(edgeMap.entrySet(),
                    Comparator.comparingDouble(entry -> entry.getValue().distanceToEdge(c1, c2)));
            clicked = min.getKey();
            int EDGE_MAX_DISTANCE = 20;
            if (edgeMap.get(clicked).distanceToEdge(c1, c2) <= EDGE_MAX_DISTANCE) {
                selectedEdgeId = clicked;
                onEdgeSelect(selectedEdgeId);
            }
        }
    }

    /**
     * Removes a listener from the graph.
     * @return returns whether was possible to add an edge.
     */
    public boolean addEdgeIfPossible() {
        if (edgePivotId != -1 && edgePivotId != selectedNodeId && !edgeExists(edgePivotId, selectedNodeId)) {
            Edge newEdge = new Edge(nodeMap.get(edgePivotId), nodeMap.get(selectedNodeId));
            edgePivotId = -1;
            selectedNodeId = -1;

            edgeMap.put(newEdge.getId(), newEdge);
            newEdge.addEdgeToNodes();
            selectedEdgeId = newEdge.getId();
            onEdgeSelect(selectedEdgeId);
            return true;
        }
        return false;
    }

    /**
     * removes edge from edge map.
     * @param edge edge to remove.
     */
    public void removeEdge(Edge edge) {
        if (edgeMap.remove(edge.getId()) == null) {
            System.err.println("edge not deleted!");
        }
    }

    /**
     * when edge is not specified, removes the selected edge from graph and connecting nodes.
     */

    public void removeEdge() {
        Edge removed = edgeMap.get(selectedEdgeId);
        removeEdge(removed);
        removed.removeEdgeFromNodes();
        selectedEdgeId = -1;
        onEdgeDeselect();
        graphModified();
    }

    public boolean edgeExists(int node1, int node2) {
        return nodeMap.get(node1).isConnectedTo(nodeMap.get(node2));
    }

    public void addArmyNode(Faction faction) {
        getSelectedNode().addArmy(new Army(faction));
        graphModified();
    }

    /**
     * Removes all nodes and edges from the graph.
     */

    public void reset() {
        nodeMap.clear();
        edgeMap.clear();
        graphModified();
        onNodeDeselect();
        onEdgeDeselect();
    }

    public Node getSelectedNode() {
        return nodeMap.get(selectedNodeId);
    }

    public Edge getSelectedEdge() {
        return edgeMap.get(selectedEdgeId);
    }

    /**
     * Simulates a battle between two armies.
     */
    public void simulateBattle() {
        boolean armDef = sim.simulate();
        battleOccured(armDef);
        graphModified();
    }

    public void removeArmy() {
        getSelectedNode().removeArmy();
        graphModified();
    }

    /**
     * Adds a listener to the graph.
     * @param listener GraphListener.
     */
    public void addGraphListener(GraphListener listener) {
        graphInteractedListeners.add(listener);
    }

    public void addNodeSelectedListener(NodeInteractedListener listener) {
        nodeInteractedListeners.add(listener);
    }

    public void addEdgeSelectedListener(EdgeInteractedListener listener) {
        edgeInteractedListeners.add(listener);
    }

    public void addBattleOccuredListener(BattleOccuredListener listener) {
        battleOccuredListeners.add(listener);
    }

    private void battleOccured(Boolean armyDied) {
        for(BattleOccuredListener listener : battleOccuredListeners) {
            listener.onBattleOccured(armyDied);
        }
    }

    private void graphModified() {
        for (GraphListener listener : graphInteractedListeners) {
            listener.graphUpdated();
        }
    }

    private void onNodeSelect(int nodeId) {
        Node node = nodeMap.get(nodeId);
        for (NodeInteractedListener listener : nodeInteractedListeners) {
            listener.nodeSelected(node);
        }
    }

    private void onNodeDeselect() {
        for (NodeInteractedListener listener : nodeInteractedListeners) {
            listener.nodeDeselected();
        }
    }

    private void onEdgeSelect(int edgeId) {
        Edge edge = edgeMap.get(edgeId);
        for (EdgeInteractedListener listener : edgeInteractedListeners) {
            listener.edgeSelected(edge);
        }
    }

    private void onEdgeDeselect() {
        for (EdgeInteractedListener listener : edgeInteractedListeners) {
            listener.edgeDeselected();
        }
    }

    @Override
    public String jsonSave(int depth) {
        JSONGenerator jg = new JSONGenerator();
        jg.appendPair("Locations", new JSONGenerator().savedObject(nodeMap.values(), depth), depth, JSONType.ARRAY);
        jg.appendPair("Roads", new JSONGenerator().savedObject(edgeMap.values(), depth), depth, JSONType.ARRAY);
        return jg.getJson();
    }
}
