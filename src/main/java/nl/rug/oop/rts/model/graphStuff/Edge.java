package nl.rug.oop.rts.model.graphStuff;

import lombok.Getter;
import lombok.Setter;
import nl.rug.oop.rts.json.JSONGenerator;
import nl.rug.oop.rts.json.JSONSaved;
import nl.rug.oop.rts.json.JSONType;
import nl.rug.oop.rts.controller.ArmyHolder;
import nl.rug.oop.rts.model.events.Event;
import nl.rug.oop.rts.model.military.Army;
import java.awt.geom.Line2D;
import java.util.ArrayList;

/**
 * Edge class.
 */
public class Edge implements ArmyHolder, JSONSaved {
    @Getter
    @Setter
    private String name;
    private final Node node1;
    private final Node node2;
    private static int nextId = 0;
    @Getter
    private final int id;
    private ArrayList<Army> armies;
    private final ArrayList<Event> events;

    /**
     * Constructor for Edge.
     * @param node1 first node of the edge.
     * @param node2 second node of the edge.
     */
    public Edge(Node node1, Node node2) {
        this.id = nextId;
        nextId++;
        name = "road" + this.id;
        this.node1 = node1;
        this.node2 = node2;
        armies = new ArrayList<>();
        events = new ArrayList<>();
    }

    public void addArmy(Army army) {
        this.armies.add(army);
    }

    public void addEvent(Event event) {
        this.events.add(event);
    }

    public Node getNode1() {
        return node1;
    }

    public Node getNode2() {
        return node2;
    }

    public boolean connectsTo(Node node) {
        return node1.getId() == node.getId() || node2.getId() == node.getId();
    }

    public void addEdgeToNodes() {
        node1.addEdge(this);
        node2.addEdge(this);
    }

    public void removeEdgeFromNodes() {
        node1.removeEdge(this);
        node2.removeEdge(this);
    }

    /**
     * removes an edge from opposite node.
     * @param node node that is opposite of node to remove.
     */
    public void removeEdgeFromOtherNode(Node node) {
        if (node.getId() == node1.getId()) {
            node2.removeEdge(this);
        } else {
            node1.removeEdge(this);
        }
    }

    public double distanceToEdge(int c1, int c2) {
        return Line2D.ptSegDist(node1.xCentre(), node1.yCentre(), node2.xCentre(), node2.yCentre(), c1, c2);
    }

    /**
     * Returns the opposite node of the edge.
     * @param origin node to find opposite of.
     * @return opposite node.
     */

    public Node destinationNode(Node origin) {
        if (origin.getId() == node1.getId()) {
            return node2;
        } else {
            return node1;
        }
    }

    /**
     * Moves army to the intended node destination.
     */

    public void moveArmiesToDestination() {

        for (Army army : armies) {
            Node destination = army.getDestinationNode();
            if (destination == null) {
                System.err.println("Army destination was not set");
            } else {
                destination.addArmy(army);
                army.setDestinationNode(null);
            }
        }
        armies.clear();
    }

    @Override
    public ArrayList<Army> getArmies() {
        return armies;
    }

    @Override
    public void setArmies(ArrayList<Army> armies) {
        this.armies = armies;
    }

    /**
     * Saves the edge to JSON.
     * @param depth depth of the edge.
     * @return JSON string.
     */
    @Override
    public String jsonSave(int depth) {
        JSONGenerator jg = new JSONGenerator();

        jg.appendPair("Id", String.valueOf(id), depth, JSONType.NUMBER);
        jg.appendPair("Name", name, depth, JSONType.STRING);
        jg.appendPair("Location1", String.valueOf(node1.getId()), depth, JSONType.NUMBER);
        jg.appendPair("Location2", String.valueOf(node2.getId()), depth, JSONType.NUMBER);
        jg.appendPair("Armies", new JSONGenerator().savedObject(armies, depth), depth, JSONType.ARRAY);
        jg.appendPair("Events", new JSONGenerator().savedObject(events, depth), depth, JSONType.ARRAY);
        return jg.getJson();
    }

    /**
     * Removes an event from the edge.
     */
    public void removeEvent() {
        if(this.events.size() > 0) {
            this.events.remove(events.get(0));
        }
    }

    public ArrayList<Event> getEvents() {
        return events;
    }
}
