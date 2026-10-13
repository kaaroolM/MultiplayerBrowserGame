package karol.multiplayertest;

import karol.multiplayertest.StatRegistry.PlayerStatRegistry;
import tools.jackson.databind.JsonNode;

public final class PlayerStatReader implements ModifierReader{

    private PlayerStats playerStats;
    public PlayerStatReader(PlayerStats playerStats){
        this.playerStats = playerStats;
    }

    @Override
    public void read(JsonNode jsonNode) {
        PlayerStatRegistry.modifyPlayerStat(playerStats, jsonNode.get("stat").asString(), jsonNode.get("value").asDouble());
    }
}
