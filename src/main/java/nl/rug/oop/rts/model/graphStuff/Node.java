package nl.rug.oop.rts.model.graphStuff;

import lombok.Getter;
import lombok.Setter;
import nl.rug.oop.rts.json.JSONGenerator;
import nl.rug.oop.rts.json.JSONSaved;
import nl.rug.oop.rts.json.JSONType;
import nl.rug.oop.rts.controller.ArmyHolder;
import nl.rug.oop.rts.model.events.Event;
import nl.rug.oop.rts.model.military.Army;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * GraphListener interface.
 */
public class Node implements ArmyHolder, JSONSaved {
    @Getter
    @Setter
    private String nameNode;
    private final Map<Integer, Edge> edges;
    @Getter
    private final int width;
    @Getter
    private final int height;
    @Getter
    private int x;
    @Getter
    private int y;
    private static int nextId = 0;
    @Getter
    private final int id;
    private ArrayList<Army> armies;
    private final ArrayList<Event> events;

    /**
     * Creates a new node storing coordinates and size, as well as user-given name and generated ID.
     * @param xCoord x-coordinate
     * @param yCoord y-coordinate
     * @param width width of node when drawn
     * @param height height of node when drawn
     */
    public Node(int xCoord, int yCoord, int width, int height) {
        this.id = nextId;
        nextId++;
        this.nameNode = "location" + id;
        this.width = width;
        this.height = height;
        this.x = xCoord;
        this.y = yCoord;
        this.edges = new HashMap<>();
        armies = new ArrayList<>();
        events = new ArrayList<>();
    }

    /**
     * Constructor for Node.
     * @param xCoord x coordinate of the node.
     * @param yCoord y coordinate of the node.
     */
    public Node(int xCoord, int yCoord) {
        this(xCoord, yCoord, 50, 50);
    }

    public void addEvent(Event event) {
        this.events.add(event);
    }

    /**
     * removes the first event from a node.
     */
    public void removeEvent() {
        if(this.events.size() > 0) {
            this.events.remove(events.get(0));
        }
    }

    public int xCentre() {
        return x + width/2;
    }

    public int yCentre() {
        return y + height/2;
    }

    public void move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public boolean inBound(int c1, int c2) {
        return c1 >= x && c1 <= x + width && c2 >= y && c2 <= y + height;
    }

    /**
     * Checks if node is connected to another node.
     * @param node the node to check.
     * @return true if connected, false otherwise.
     */

    public boolean isConnectedTo(Node node) {
        AtomicBoolean connected = new AtomicBoolean(false);
        edges.forEach((id, edge) -> {
            if (!connected.get() && edge.connectsTo(node)) {
                connected.set(true);
            }
        });
        return connected.get();
    }

    /**
     * Moves all armies to edges.
     */

    public void moveArmiesToEdges() {
        int noEdges = edges.size();
        if (noEdges > 0) {
            Random rng = new Random();
            Object[] edgesArray = edges.values().toArray();
            for (Army army : armies) {
                Edge randomEdge = (Edge)edgesArray[rng.nextInt(edgesArray.length)];
                army.setDestinationNode(randomEdge.destinationNode(this));
                randomEdge.addArmy(army);
            }
            armies.clear();
        }
    }

    public void addEdge(Edge edge) {
        edges.put(edge.getId(), edge);
    }

    public void removeEdge(Edge edge) {
        edges.remove(edge.getId());
    }

    /**
     * called when deleting node, removes all connecting edges from graph and also from opposite node.
     * @param graph reference to parent graph.
     */
    public void removeEdgesFromGraph(Graph graph) {
        edges.forEach((id, edge) -> {
            graph.removeEdge(edge);
            edge.removeEdgeFromOtherNode(this);
        });
    }

    public void addArmy(Army army) {
        this.armies.add(army);
    }

    /**
     * removes the first army from a node.
     */

    public void removeArmy() {
        if(this.getArmies().size() > 0) {
            this.armies.remove(armies.get(0));
        }
    }

    @Override
    public ArrayList<Army> getArmies() {
        return armies;
    }

    @Override
    public void setArmies(ArrayList<Army> armies) {
        this.armies = armies;
    }

    @Override
    public String jsonSave(int depth) {
        JSONGenerator jg = new JSONGenerator();
        jg.appendPair("Id", String.valueOf(id), depth, JSONType.NUMBER);
        jg.appendPair("Name", nameNode, depth, JSONType.STRING);
        jg.appendPair("Armies", new JSONGenerator().savedObject(armies, depth), depth, JSONType.ARRAY);
        jg.appendPair("Events", new JSONGenerator().savedObject(events, depth), depth, JSONType.ARRAY);
        return jg.getJson();
    }

    public ArrayList<Event> getEvents() {
        return events;
    }
}
