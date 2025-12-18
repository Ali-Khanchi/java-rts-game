package nl.rug.oop.rts.view.mainFrame.optionsMenu;

import nl.rug.oop.rts.controller.armyActionListeners.AddArmyNodeActionListener;
import nl.rug.oop.rts.controller.NodeInteractedListener;
import nl.rug.oop.rts.controller.armyActionListeners.RemoveArmyNodeActionListener;
import nl.rug.oop.rts.controller.eventActionListeners.AddEventNodeActionListener;
import nl.rug.oop.rts.controller.eventActionListeners.RemoveEventNodeActionListener;
import nl.rug.oop.rts.controller.renamingActionListeners.RenameNodeActionListener;
import nl.rug.oop.rts.model.graphStuff.Graph;
import nl.rug.oop.rts.model.graphStuff.Node;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * NodeMenu class.
 */
public class NodeMenu extends JPanel implements NodeInteractedListener {
    private JTextField jft;
    private final Graph graph;

    /**
     * Constructor for the left menu.
     * @param graph Graph
     */
    public NodeMenu(Graph graph) {
        this.graph = graph;
        super.setLayout(new GridLayout(7, 1));
        super.setMinimumSize(new Dimension(200, 400));
        Container top = nodeNameMenu();
        ActionListener incrementEvents = new AddEventNodeActionListener(graph, new EventsComboBox());
        ActionListener decrementEvents = new RemoveEventNodeActionListener(graph);
        Container mid = new OptionsContainer("Events", incrementEvents, decrementEvents);
        Container bot = armiesMenu();
        super.setBackground(Color.DARK_GRAY);
        super.add(top);
        super.add(mid);
        super.add(bot);
    }

    private Container nodeNameMenu() {
        Container top = new Container();
        top.setLayout(new FlowLayout());
        jft = new JTextField("not selected");
        JButton changeType = new JButton("Change name");
        changeType.addActionListener(new RenameNodeActionListener(jft, graph));
        top.add(changeType);
        top.add(jft, FlowLayout.LEFT);
        top.setPreferredSize(new Dimension(200, 50));
        top.setBackground(Color.DARK_GRAY);
        return top;
    }

    /**
     * Creates the bottom menu, this menu focuses on adding and removing an army from a node.
     * @return Container
     */
    private OptionsContainer armiesMenu() {
        JComboBox<String> factions = new JComboBox<>();
        factions.addItem("Men");
        factions.addItem("Elves");
        factions.addItem("Dwarves");
        factions.addItem("Mordor");
        factions.addItem("Isengard");
        ActionListener incrementArmies = new AddArmyNodeActionListener(graph, factions);
        ActionListener decrementArmies = new RemoveArmyNodeActionListener(graph);
        return new OptionsContainer("Armies", incrementArmies, decrementArmies);
    }

    @Override
    public void nodeSelected(Node node) {
        jft.setText(node.getNameNode());
    }

    @Override
    public void nodeDeselected() {

    }
}
