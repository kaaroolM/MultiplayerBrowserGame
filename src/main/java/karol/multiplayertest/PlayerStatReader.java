package karol.multiplayertest;

import tools.jackson.databind.JsonNode;

public final class PlayerStatReader implements ModifierReader{
    @Override
    public void read(JsonNode jsonNode) {
        PlayerStats playerStat = new PlayerStats();
        PlayerStatRegistry.modifyPlayerStat(playerStat, jsonNode.get("stat").asString(), jsonNode.get("value").asDouble());

    }
}
