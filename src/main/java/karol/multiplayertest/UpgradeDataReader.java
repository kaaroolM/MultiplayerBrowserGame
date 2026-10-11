package karol.multiplayertest;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public class UpgradeDataReader {

    private static final String DEFAULT_UPGRADE_DATA_PATH = "upgrades.json";

    private final ObjectMapper objectMapper = new ObjectMapper();

    public Map<String, UpgradeData> readDefaultUpgradeData() throws IOException {
        return readUpgradeData(DEFAULT_UPGRADE_DATA_PATH);
    }

    public Map<String, UpgradeData> readUpgradeData(String resourcePath) throws IOException {
        ClassLoader classLoader = UpgradeDataReader.class.getClassLoader();

        // Upgrade data is stored as a classpath resource so it works both in the IDE
        // and after Gradle packages the app.
        try (InputStream inputStream = classLoader.getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IOException("Could not find upgrade data resource: " + resourcePath);
            }

            // The JSON root is an object keyed by upgrade ID, for example:
            // "SINE_BULLETS": { "name": "...", "modifiers": [...] }
            // Keeping the key as a String lets this reader work before UpgradeType exists.
            return objectMapper.readValue(
                    inputStream,
                    new TypeReference<Map<String, UpgradeData>>() {}
            );
        }
    }
}
