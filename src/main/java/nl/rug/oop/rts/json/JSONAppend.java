package nl.rug.oop.rts.json;

/**
 * Class that handles formatting of different JSON types.
 */
public class JSONAppend {
    public JSONAppend() {
    }

    /**
     * formats number JSON type.
     * @param add number to add
     * @return JSON number
     */
    public String appendNumber(Integer add) {
        return add.toString();
    }

    /**
     * formats string JSON type.
     * @param add string to add
     * @return JSON string
     */
    public String appendString(String add) {
        return "\"" + add + "\"";
    }

    /**
     * formats array JSON type.
     * @param add array to add
     * @param depth depth of indentation
     * @return JSON array
     */
    public String appendArray(String add, int depth) {
        String array = "[";
        if (add.length() != 0) {
            array = array.concat(fillObjectArray(add, depth));
        }
        return array + "]";
    }

    /**
     * formats object JSON type.
     * @param add object to add
     * @param depth depth of indentation
     * @return JSON object
     */
    public String appendObject(String add, int depth) {
        String object = indent(depth) + "{";
        if (add.length() != 0) {
            object = object.concat(fillObjectArray(add, depth));
        }
        return object + "}";
    }

    /**
     * Formats inside of object/array, also removes comma from last element and indent accordingly.
     * @param add JSON filling array/object.
     * @param depth Depth of indentation
     * @return Correctly formatted JSON.
     */
    public String fillObjectArray(String add, int depth) {
        return "\n" + add.substring(0, add.length() - 2) + "\n" + indent(depth);
    }

    /**
     * formats true JSON type.
     * @return JSON true
     */
    @SuppressWarnings("SameReturnValue")
    public String appendTrue() {
        return "true";
    }

    /**
     * formats false JSON type.
     * @return JSON false
     */
    public String appendFalse() {
        return "false";
    }

    /**
     * formats null JSON type.
     * @return JSON null
     */
    public String appendNull() {
        return "null";
    }

    /**
     * appropriately indents.
     * @param depth level to indent
     * @return appropriate indentation
     */
    public String indent(int depth) {
        return "\t".repeat(depth);
    }

}
