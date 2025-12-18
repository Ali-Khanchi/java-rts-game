package nl.rug.oop.rts.json;

import javax.swing.*;
import java.util.Arrays;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Saves a JSON file to a directory of the user's choice.
 */
public class JSONSaveAsFile {
    private final String json;
    private final Character[] INVALID_CHARS = {'\0', '\\', '/', ':', '"', '*', '?', '<', '>', '|'};

    public JSONSaveAsFile(String json) {
        this.json = json;
    }

    /**
     * Check to see if the filename provided is valid.
     * @param fileName name of file chosen by user
     * @return whether it's valid or not
     */
    public boolean isValidFileName(String fileName) {
        if (fileName == null || fileName.length() == 0) {
            return false;
        }
        return  Arrays.stream(INVALID_CHARS).noneMatch(ch -> fileName.contains(ch.toString())) &&
                !fileName.endsWith(".");
    }

    /**
     * Saves the JSON file.
     */
    public void saveFile() {
        JFileChooser jf = new JFileChooser();
        jf.showSaveDialog(null);
        File saveLoc = jf.getSelectedFile();
        if (saveLoc == null) {
            return;
        }
        String saveLocFile = saveLoc.getAbsolutePath();
        File absSaveLoc = new File(saveLocFile);
        File saveDirectory = new File(absSaveLoc.toURI());

        if (!isValidFileName(saveDirectory.getName())) {
            JOptionPane.showMessageDialog(null, "Invalid file name provided.");
            saveFile();
            return;
        }

        try (FileWriter fos = new FileWriter(saveDirectory + ".json")) {
            fos.write(json);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "File not found.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving file.");
        }
    }
}
