package nl.rug.oop.rts.controller.graphActionListeners;

import nl.rug.oop.rts.util.SoundPlayer;
import nl.rug.oop.rts.model.graphStuff.Graph;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Adds a node to the graph.
 */
public class AddNodeActionListener implements ActionListener {
    private final Graph graph;

    public AddNodeActionListener(Graph graph) {
        this.graph = graph;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SoundPlayer.getInstance().playSound("CannonDep");
        graph.addNode();
    }
}
