package nl.rug.oop.rts.controller;

import nl.rug.oop.rts.json.JSONGenerator;
import nl.rug.oop.rts.json.JSONSaved;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Action listener generates JSON for the specified model.
 */
public class JSONSaveActionListener  implements ActionListener {
    private final JSONSaved model;
    private final JSONGenerator jg;

    public JSONSaveActionListener(JSONSaved model) {
        this.model = model;
        this.jg = new JSONGenerator();
    }

    /**
     * Invoked when an action occurs.
     *
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        jg.generate(model);
    }
}
