package nl.rug.oop.rts.view.mainFrame.optionsMenu;

import nl.rug.oop.rts.controller.EdgeInteractedListener;
import nl.rug.oop.rts.controller.eventActionListeners.AddEventEdgeActionListener;
import nl.rug.oop.rts.controller.eventActionListeners.RemoveEventEdgeActionListener;
import nl.rug.oop.rts.controller.renamingActionListeners.RenameEdgeActionListener;
import nl.rug.oop.rts.model.graphStuff.Edge;
import nl.rug.oop.rts.model.graphStuff.Graph;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * EdgeMenu class.
 */
public class EdgeMenu extends JPanel implements EdgeInteractedListener {
    private JTextField jft;
    private final Graph graph;

    /**
     * Constructor for the edge menu.
     * @param graph graph including all edges.
     */
    public EdgeMenu(Graph graph) {
        this.graph = graph;
        super.setLayout(new GridLayout(7, 1));
        super.setMinimumSize(new Dimension(200, 400));
        Container top = edgeNameMenu();
        ActionListener incrementEvents = new AddEventEdgeActionListener(graph, new EventsComboBox());
        ActionListener decrementEvents = new RemoveEventEdgeActionListener(graph);
        Container mid = new OptionsContainer("Events", incrementEvents, decrementEvents);
        super.add(top);
        super.add(mid);
    }

    /**
     * Creates the top menu of the left menu.
     * @return top menu container.
     */
    private Container edgeNameMenu() {
        Container top = new Container();
        top.setLayout(new FlowLayout());
        jft = new JTextField("not selected");
        JButton changeType = new JButton("Change name");
        changeType.addActionListener(new RenameEdgeActionListener(jft, graph));
        top.add(changeType);
        top.add(jft, FlowLayout.LEFT);
        top.setPreferredSize(new Dimension(200, 50));
        top.setBackground(Color.DARK_GRAY);
        return top;
    }

    @Override
    public void edgeSelected(Edge edge) {
        jft.setText(edge.getName());
    }

    @Override
    public void edgeDeselected() {

    }
}
