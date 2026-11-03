package karol.multiplayertest;

import karol.multiplayertest.StatRegistry.BulletMovementFactory;
import karol.multiplayertest.StatRegistry.BulletStatFactory;
import karol.multiplayertest.StatRegistry.PlayerStatFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

@Component
public class UpgradeDataReader implements CommandLineRunner {

    private static final String DEFAULT_UPGRADE_DATA_PATH = "upgrades.json";

    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void run(String... args) throws Exception {
        readUpgradeData(DEFAULT_UPGRADE_DATA_PATH);
    }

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

            JsonNode jsonNode = objectMapper.readTree(inputStream);

            //For each upgrade
            for (Map.Entry<String, JsonNode> upgradeEntry : jsonNode.properties()) {
                String upgradeId = upgradeEntry.getKey();
                JsonNode upgradeJsonNode = upgradeEntry.getValue();

                String name = upgradeJsonNode.get("name").asString();
                String description = upgradeJsonNode.get("description").asString();
                String icon = upgradeJsonNode.get("icon").asString();

                JsonNode modifiersJsonNode = upgradeJsonNode.get("modifiers");

                Upgrade upgrade = new Upgrade();
                upgrade.setName(name);
                upgrade.setDescription(description);
                upgrade.setIcon(icon);

                //For each modifier
                for (JsonNode modifierJsonNode : modifiersJsonNode) {
                    handleModifier(modifierJsonNode, upgrade);
                }
                UpgradeRegistry.registerUpgrade(upgradeId, upgrade);
            }
        }
    }

    private void handleModifier(JsonNode modifierNode, Upgrade upgrade){
        String type = modifierNode.get("type").asString();

        //Switch case for now
        //This switch case can later be replaced by ANOTHER hashmap >:)
        switch (type) {
            case "PLAYER_STAT" -> upgrade.addPlayerModifier(PlayerStatFactory.createPlayerStatModifier(
                    modifierNode.get("stat").asString(),
                    modifierNode.get("value").asDouble()
            ));
            case "BULLET_STAT" -> upgrade.addBulletModifier(BulletStatFactory.createBulletStatModifier(
                    modifierNode.get("stat").asString(),
                    modifierNode.get("value").asDouble()
            ));
            case "BULLET_MOVEMENT" -> {
                upgrade.addBulletModifier(BulletMovementFactory.createBulletMovementModifier(
                        modifierNode.get("movement").asString(),
                        modifierNode
                ));
            }
        }
    }
}
