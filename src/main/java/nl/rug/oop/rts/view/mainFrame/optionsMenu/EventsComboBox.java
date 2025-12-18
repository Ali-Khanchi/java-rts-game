package nl.rug.oop.rts.view.mainFrame.optionsMenu;

import javax.swing.*;

/**
 * combo box with fixed event names.
 */
public class EventsComboBox extends JComboBox<String> {
    /**
     * construct combo box and adds its options.
     */
    public EventsComboBox() {
        addItem("Add Weaponry");
        addItem("Add Reinforcement");
        addItem("Add Natural Disaster");
    }

}
