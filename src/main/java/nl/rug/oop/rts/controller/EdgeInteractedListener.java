package nl.rug.oop.rts.controller;

import nl.rug.oop.rts.model.graphStuff.Edge;

/**
 * listener to selecting/deselecting an edge.
 */
public interface EdgeInteractedListener {
    void edgeSelected(Edge edge);

    void edgeDeselected();
}
