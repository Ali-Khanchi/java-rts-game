package nl.rug.oop.rts;

import com.formdev.flatlaf.FlatDarculaLaf;
import nl.rug.oop.rts.util.SoundPlayer;
import nl.rug.oop.rts.view.mainFrame.MainFrame;
import javax.swing.*;

/**
 * Main class of the application. Add more details here.
 */

public class Main {

    /**
     * Sets up ui in separate thread.
     * @param args Commandline arguments.
     */

    public static void main(String[] args) {
        FlatDarculaLaf.setup(); // Dark mode
        SoundPlayer.getInstance().playSound("legAre");
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
