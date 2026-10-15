package karol.multiplayertest;

import karol.multiplayertest.StatRegistry.PlayerStatRegistry;
import tools.jackson.databind.JsonNode;

public final class PlayerStatReader implements ModifierReader{
    @Override
    public Object read(JsonNode jsonNode, Object target) {
//
//        PlayerStatRegistry.modifyPlayerStat((PlayerStats) target,
//                jsonNode.get("stat").asString(),
//                jsonNode.get("value").asDouble());
        return null;
    }

}
