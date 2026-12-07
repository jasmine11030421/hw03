import java.util.ArrayList;
import java.util.HashMap;

public class ModelPart {
    private String name;
    private ArrayList<ModelPart> children = new ArrayList<ModelPart>();

    public ModelPart(String name) {
        // TODO: Initialize the Model Part by setting the name.
    }

    public void setName(String name) {
        // TODO: Set the name of the Model Part
    }

    public String getName() {
        // TODO: return the name of the part
        return "";
    }

    public void addChild(ModelPart part) {
        // TODO: Add the child to a list of ModelPart children
    }

    public ModelPart getPart(String name) {
        // TODO: Search through the children and return the part that
        //       matches the part name.  If it is not found, return null
        return new ModelPart("");
    }

    public String toJSON() {
        // TODO: Return a string in JSON format, which looks like the following:
        //       {"name": "<part name>", "<prop1 key>": "<prop1 value>"", "<prop2 key>": "<prop2 value>", "children": [{...},{...},...]}
        //       * You will need to concatonate the string together and return it.
        //       * You will need to loop through the properties and add it to the string
        //       * You will need to loop through the children and call toJSON for each child to get these values.
        //         (This is the composite pattern)
        //       * The name is done for you.

        String json = "{\"name\": \"" + getName() + "\"";

        // TODO: add properties

        if (children.size() > 0) {
            json += ", \"children\":[";

            // TODO: add children

            json += "]";

        }

        json += "]}";

        return json;
    }

    String getPropertyValue(String key) {
        // TODO: Lookup property value.  Return an empty string if it isn't found.
        return "";
    }

    void addProperty(String key, String val) {
        // TODO: Add property to properties
    }

    public ArrayList<ModelPart> getChildren() {
        return children;
    }

}
