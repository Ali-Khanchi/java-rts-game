package nl.rug.oop.rts.json;

/**
 * Interface for classes that can be saved as JSON.
 */
public interface JSONSaved {
    String jsonSave(int depth);
}
