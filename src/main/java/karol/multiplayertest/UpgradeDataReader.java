package karol.multiplayertest;

import karol.multiplayertest.StatRegistry.PlayerStatRegistry;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public class UpgradeDataReader {

    private static final String DEFAULT_UPGRADE_DATA_PATH = "upgrades.json";

    private final ObjectMapper objectMapper = new ObjectMapper();


    public void readUpgradeData(String resourcePath) throws IOException {
        ClassLoader classLoader = UpgradeDataReader.class.getClassLoader();

        // Upgrade data is stored as a classpath resource so it works both in the IDE
        // and after Gradle packages the app.
        try (InputStream inputStream = classLoader.getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IOException("Could not find upgrade data resource: " + resourcePath);
            }

            // The JSON root is an object keyed by upgrade ID, for example:
            // "SINE_BULLETS": { "name": "...", "modifiers": [...] }

            PlayerStats playerStats = new PlayerStats();
            BulletStats bulletStats = new BulletStats();

            JsonNode jsonNode = objectMapper.readTree(inputStream);


            //For each upgrade
            for (Map.Entry<String, JsonNode> upgradeEntry : jsonNode.properties()) {
                String upgradeId = upgradeEntry.getKey();
                JsonNode upgradeJsonNode = upgradeEntry.getValue();

                String name = upgradeJsonNode.get("name").asString();
                String description = upgradeJsonNode.get("description").asString();
                JsonNode modifiersJsonNode = upgradeJsonNode.get("modifiers");

                //For each modifier
                for (JsonNode modifierJsonNode : modifiersJsonNode) {
                    handleModifier(modifierJsonNode, playerStats, bulletStats);
                }

            }

            return;
        }
    }

    public void handleModifier(JsonNode modifierNode, Upgrade upgrade){
        String type = modifierNode.get("type").asString();

        switch (type) {
            case "PLAYER_STAT" -> PlayerStatRegistry.modifyPlayerStat(
                    upgrade,
                    modifierNode.get("stat").asString(),
                    modifierNode.get("value").asDouble()
            );
            case "BULLET_STAT" -> BulletStatRegistry.modifyBulletStat(
                    ,
                    modifierNode.get("stat").asString(),
                    modifierNode.get("value").asDouble()
            );
            case "BULLET_EFFECT" -> {
            }
            case "BULLET_MOVEMENT" -> {
            }
        }
    }
}
