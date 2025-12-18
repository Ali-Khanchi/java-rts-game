package nl.rug.oop.rts.model.simulation;

import nl.rug.oop.rts.model.events.Event;
import nl.rug.oop.rts.model.graphStuff.Graph;

import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Simulation class.
 */
public class Simulation {
    private final Graph graph;
    private final Battle battleArena;

    /**
     * Constructor for Simulation.
     * @param graph graph of the game.
     */
    public Simulation(Graph graph) {
        this.graph = graph;
        this.battleArena = new Battle();
    }

    /**
     * Simulates the game.
     * @return true if the army is defeated otherwise returns false.
     */
    public boolean simulate() {
        AtomicBoolean armyDefeated = new AtomicBoolean(false);

        graph.getNodeMap().forEach((id, node) -> {
            boolean armDef = battleArena.startBattle(node);
            if (armDef) {
                armyDefeated.set(true);
            }
            node.moveArmiesToEdges();
        });

        graph.getEdgeMap().forEach((id, edge) -> {
            boolean armDef = battleArena.startBattle(edge);
            if (armDef) {
                armyDefeated.set(true);
            }
            edge.moveArmiesToDestination();
        });

        graph.getNodeMap().forEach((id, node) -> {
            boolean armDef = battleArena.startBattle(node);
            if (armDef) {
                armyDefeated.set(true);
            }
        });

        natDisNodes();
        natDisEdges();
        return armyDefeated.get();
    }

    /**
     * Simulates the natural disasters on the nodes.
     */
    public void natDisNodes() {
        graph.getNodeMap().forEach((id, node) -> {
            for (Event event : node.getEvents()) {
                for (int i = 0; i < node.getArmies().size(); i++) {
                    Random random = new Random();
                    int chance = random.nextInt(100);
                    if (chance < 50) {
                        event.applyEvent(node.getArmies().get(i));
                    }
                }
            }
        });
    }

    /**
     * Simulates the natural disasters on the edges.
     */
    public void natDisEdges() {
        graph.getEdgeMap().forEach((id, edge) -> {
            for (Event event : edge.getEvents()) {
                for (int i = 0; i < edge.getArmies().size(); i++) {
                    Random random = new Random();
                    int chance = random.nextInt(100);
                    if (chance < 50) {
                        event.applyEvent(edge.getArmies().get(i));
                    }
                }
            }
        });
    }
}
