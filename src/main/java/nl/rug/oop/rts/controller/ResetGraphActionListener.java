package nl.rug.oop.rts.controller;

import nl.rug.oop.rts.util.SoundPlayer;
import nl.rug.oop.rts.model.graphStuff.Graph;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Handles resetting the graph.
 */
public class ResetGraphActionListener implements ActionListener {
    private final Graph graph;

    public ResetGraphActionListener(Graph graph) {
        this.graph = graph;
    }

    /**
     * Invoked when an action occurs.
     *
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        SoundPlayer.getInstance().playSound("ResetGraph");
        graph.reset();
    }
}
