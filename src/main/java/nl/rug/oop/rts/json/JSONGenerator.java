package nl.rug.oop.rts.json;

import lombok.Getter;

import java.util.Collection;

/**
 * Generates a JSON file from the current state of the game.
 */

public class JSONGenerator {
    @Getter
    private String json;
    private final JSONAppend jsonAppend;

    public JSONGenerator() {
        this.json = "";
        this.jsonAppend = new JSONAppend();
    }

    /**
     * generates and saves the JSON for a JSONSaved class.
     * @param model model to generate JSON for.
     */
    public void generate(JSONSaved model) {
        json = appendValue(model.jsonSave(1), 0, JSONType.OBJECT);
        json = json.substring(0, json.length() - 2);
        json = json.concat("\n");
        new JSONSaveAsFile(json).saveFile();
        //System.out.println(json);
    }

    /**
     * Appends a value to the JSON file.
     * @param add the string of the value to add.
     * @param depth the depth of indentation in the JSON file.
     * @param type The type of the value.
     * @return returns the value to be appended
     */
    @SuppressWarnings("RedundantLabeledSwitchRuleCodeBlock")
    public String appendValue(String add, int depth, JSONType type) {
        String concat;
        switch (type) {
            case STRING -> {
                concat = jsonAppend.appendString(add);
            }
            case NUMBER -> {
                concat = jsonAppend.appendNumber(Integer.valueOf(add));
            }
            case OBJECT -> {
                concat = jsonAppend.appendObject(add, depth);
            }
            case ARRAY -> {
                concat = jsonAppend.appendArray(add, depth);
            }
            case TRUE -> {
                concat = jsonAppend.appendTrue();
            }
            case FALSE -> {
                concat = jsonAppend.appendFalse();
            }
            default -> {
                concat = jsonAppend.appendNull();
            }
        }
        return concat + ",\n";
    }

    /**
     * Appends a key-value pair to the JSON file.
     * @param key the key to append.
     * @param value the value to append.
     * @param depth the depth of indentation in the JSON file.
     * @param type the type of the value.
     */

    public void appendPair(String key, String value, int depth, JSONType type) {
        json = json.concat(jsonAppend.indent(depth) + "\"" + key + "\": " + appendValue(value, depth, type));
    }

    /**
     * Saves a collection of JSONSaved objects.
     * @param values the collection of objects to save.
     * @param depth the depth of indentation in the JSON file.
     * @return the JSON file as a string.
     */
    public String savedObject(Collection<? extends JSONSaved> values, int depth) {
        json = "";
        depth++;
        for (JSONSaved model : values) {
            json = json.concat(appendValue(model.jsonSave(depth+1), depth, JSONType.OBJECT));
        }
        return json;
    }
}
