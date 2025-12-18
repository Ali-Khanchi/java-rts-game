package nl.rug.oop.rts.controller;

import nl.rug.oop.rts.util.SoundPlayer;
import nl.rug.oop.rts.model.graphStuff.Graph;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Simulates a battle.
 */
public class SimulateActionListener implements ActionListener {
    private final Graph graph;

    public SimulateActionListener(Graph graph) {
        this.graph = graph;
    }

    /**
     * Invoked when an action occurs.
     * @param e the event to be processed
     */

    @Override
    public void actionPerformed(ActionEvent e) {
        SoundPlayer.getInstance().playSound("BatStart");
        graph.simulateBattle();
    }
}
