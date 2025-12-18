package nl.rug.oop.rts.view.mainFrame.optionsMenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * blueprint for events/armies container, shortens code significantly.
 */
public class OptionsContainer extends Container {
    /**
     * constructs container.
     * @param label label to be displayed to user
     * @param incrementAction action called by increment button
     * @param decrementAction action called by decrement button
     */
    public OptionsContainer(String label, ActionListener incrementAction, ActionListener decrementAction) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel topName = new JLabel(label);
        add(topName, gbc);
        gbc.gridy++;
        JButton addEvent  = new PlusMinusButton("+", incrementAction);
        add(addEvent, gbc);
        gbc.gridx++;
        JButton removeEvent = new PlusMinusButton("-", decrementAction);
        add(removeEvent, gbc);
    }
}
