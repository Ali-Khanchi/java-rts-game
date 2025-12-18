package nl.rug.oop.rts.view.mainFrame;

import javax.swing.*;
import java.awt.*;

/**
 * Panel that displays you have not yet selected anything.
 */
public class SelectItemPanel extends JPanel{
    /**
     * Constructor for the select item panel.
     */

    public SelectItemPanel() {
        super.setMinimumSize(new Dimension(200, 400));
        JTextArea label = new JTextArea("Select an item\nto see its properties");
        super.add(label);
    }
}
