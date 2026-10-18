package karol.multiplayertest.StatRegistry;

import karol.multiplayertest.Modifiers.BulletModifier;
import karol.multiplayertest.Modifiers.BulletStatModifier;
import karol.multiplayertest.Modifiers.SineWaveModifier;
import tools.jackson.databind.JsonNode;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class BulletMovementFactory {


    private static final Map<String, Function<JsonNode, BulletModifier>> movementMap;

    static {
        movementMap = new HashMap<>();

        movementMap.put("Sine", jsonNode -> {
            SineWaveModifier modifier = new SineWaveModifier();
            modifier.setFrequency(jsonNode.has("frequency") ? jsonNode.get("frequency").asDouble() : 3);
            modifier.setMagnitude(jsonNode.has("magnitude") ? jsonNode.get("magnitude").asDouble() : 4);
            return modifier;
        });


    }

    public static BulletModifier createBulletMovementModifier(String statName, JsonNode jsonNode) {

        return movementMap.get(statName).apply(jsonNode);
    }
}
