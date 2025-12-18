package nl.rug.oop.rts.controller.armyActionListeners;

import nl.rug.oop.rts.model.graphStuff.Graph;
import nl.rug.oop.rts.model.military.Faction;
import nl.rug.oop.rts.util.SoundPlayer;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Adds an army node to the graph.
 */

public class AddArmyNodeActionListener implements ActionListener {
    private final Graph graph;
    private final JComboBox<String> factions;

    public AddArmyNodeActionListener(Graph graph, JComboBox<String> factions) {
        this.graph = graph;
        this.factions = factions;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showOptionDialog(null, factions, "Select a Faction",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, null, null);

        String selectedFaction = (String) factions.getSelectedItem();
        SoundPlayer.getInstance().playSound("BarbAttack");
        if (selectedFaction != null) {
            switch (selectedFaction) {
                case "Men" -> graph.addArmyNode(Faction.Men);
                case "Elves" -> graph.addArmyNode(Faction.Elves);
                case "Dwarves" -> graph.addArmyNode(Faction.Dwarves);
                case "Mordor" -> graph.addArmyNode(Faction.Mordor);
                case "Isengard" -> graph.addArmyNode(Faction.Isengard);
            }
        }
    }
}
