package nl.rug.oop.rts.view.mainFrame.optionsMenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * blueprint for increment/decrement buttons, helps shorten code.
 */
public class PlusMinusButton extends JButton {
    /**
     * constructor for button.
     * @param label label displayed to user
     * @param action action to be called by button
     */
    public PlusMinusButton(String label, ActionListener action) {
        super(label);
        addActionListener(action);
        setPreferredSize(new Dimension(100, 50));
    }
}
