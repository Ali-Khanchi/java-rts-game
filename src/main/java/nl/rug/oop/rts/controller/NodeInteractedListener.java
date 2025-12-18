package nl.rug.oop.rts.controller;

import nl.rug.oop.rts.model.graphStuff.Node;

/**
 * listener to selecting/deselecting a node.
 */
public interface NodeInteractedListener {
    void nodeSelected(Node node);

    void nodeDeselected();
}
