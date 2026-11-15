package karol.multiplayertest.StatRegistry;

import karol.multiplayertest.Modifiers.*;
import tools.jackson.databind.JsonNode;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class BulletMovementFactory {


    private static final Map<String, Function<JsonNode, BulletModifier>> movementMap;

    static {
        movementMap = new HashMap<>();

        movementMap.put("sine", jsonNode -> {
            SineWaveModifier modifier = new SineWaveModifier();
            modifier.setFrequency(jsonNode.has("frequency") ? jsonNode.get("frequency").asDouble() : 3);
            modifier.setMagnitude(jsonNode.has("magnitude") ? jsonNode.get("magnitude").asDouble() : 4);
            return modifier;
        });
        movementMap.put("chaotic", jsonNode -> {
            ChaoticPathModifier modifier = new ChaoticPathModifier();
            modifier.setTimePeriod(jsonNode.has("time_period") ? jsonNode.get("time_period").asDouble() : 2);
            return modifier;
        });
        movementMap.put("orbit", jsonNode -> {
            OrbitModifier modifier = new OrbitModifier();
            modifier.setFrequency(jsonNode.has("frequency") ? jsonNode.get("frequency").asDouble() : 1.5);
            return modifier;
        });
        movementMap.put("splitonexpire", jsonNode -> new SplitOnExpireModifier(
                jsonNode.has("count") ? jsonNode.get("count").asInt() : 5
        ));
        movementMap.put("rocket", jsonNode -> {
            RocketModifier modifier = new RocketModifier();
            modifier.setAcceleration(jsonNode.has("acceleration") ? jsonNode.get("acceleration").asDouble() : 1.01);
            modifier.setUpdateDelay(jsonNode.has("update_delay") ? jsonNode.get("update_delay").asDouble() : 0.5);
            return modifier;
        });
        movementMap.put("ricochet", jsonNode -> new RicochetModifier());


    }

    public static BulletModifier createBulletMovementModifier(String statName, JsonNode jsonNode) {

        return movementMap.get(statName.toLowerCase()).apply(jsonNode);
    }
}
