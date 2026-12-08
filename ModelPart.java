import java.util.ArrayList;
import java.util.HashMap;

public class ModelPart {
    private String name;
    private ArrayList<ModelPart> children = new ArrayList<ModelPart>();
    private HashMap<String, String> properties = new HashMap<String, String>();

    public ModelPart(String name) {
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addChild(ModelPart part) {
        children.add(part);
    }

    public ModelPart getPart(String name) {
        for (ModelPart child : children) {
            if (child.getName().equals(name)) {
                return child;
            }
        }
        return null;
    }

    public String toJSON() {
        String json = "{\"name\":\"" + escapeJSON(getName()) + "\"";

        for (String key : properties.keySet()) {
            json += ",\"" + escapeJSON(key) + "\":\""
                    + escapeJSON(properties.get(key)) + "\"";
        }

        if (children.size() > 0) {
            json += ",\"children\":[";
            for (int i = 0; i < children.size(); i++) {
                if (i > 0) {
                    json += ",";
                }
                json += children.get(i).toJSON();
            }
            json += "]";
        }

        return json + "}";
    }

    // Escape string characters that have a special meaning in JSON.
    private static String escapeJSON(String value) {
        String escaped = "";
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '"': escaped += "\\\""; break;
                case '\\': escaped += "\\\\"; break;
                case '\b': escaped += "\\b"; break;
                case '\f': escaped += "\\f"; break;
                case '\n': escaped += "\\n"; break;
                case '\r': escaped += "\\r"; break;
                case '\t': escaped += "\\t"; break;
                default:
                    if (c < 0x20) {
                        escaped += String.format("\\u%04x", (int) c);
                    } else {
                        escaped += c;
                    }
            }
        }
        return escaped;
    }

    String getPropertyValue(String key) {
        return properties.getOrDefault(key, "");
    }

    void addProperty(String key, String val) {
        properties.put(key, val);
    }

    public ArrayList<ModelPart> getChildren() {
        return children;
    }
}
