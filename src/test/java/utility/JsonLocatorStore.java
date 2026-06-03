package utility;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;

public class JsonLocatorStore {

    private final JsonNode root;
    private final String resourcePath;

    public JsonLocatorStore(String resourcePath) {
        this.resourcePath = resourcePath;
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IllegalArgumentException("Locator resource not found on classpath: " + resourcePath);
            }
            this.root = new ObjectMapper().readTree(in);
        } catch (IOException e) {
            throw new RuntimeException("Error reading locator JSON: " + resourcePath, e);
        }
    }

    public String get(String page, String key) {
        JsonNode pageNode = root.get(page);
        if (pageNode == null) {
            throw new IllegalArgumentException(
                    "Page block not found: " + page + " in " + resourcePath);
        }
        JsonNode value = pageNode.get(key);
        if (value == null || value.asText().isBlank()) {
            throw new IllegalArgumentException(
                    "Locator not found or empty: " + page + "." + key + " in " + resourcePath);
        }
        return value.asText();
    }
}
