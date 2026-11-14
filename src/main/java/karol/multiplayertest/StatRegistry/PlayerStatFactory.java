package karol.multiplayertest.StatRegistry;

import karol.multiplayertest.Modifiers.*;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class PlayerStatFactory {
    private static final Map<String, BiConsumer<PlayerStatModifier, Double>> statMap;

    static {
        statMap = new HashMap<>();

        statMap.put("health", PlayerStatModifier::multiplyHealth);
        statMap.put("acceleration", PlayerStatModifier::multiplyAcceleration);
        statMap.put("maxspeed", PlayerStatModifier::multiplyMaxSpeed);
        statMap.put("firerate", PlayerStatModifier::multiplyFireRate);
        statMap.put("regeneration", PlayerStatModifier::multiplyRegeneration);
        statMap.put("multishot", PlayerStatModifier::addMultishot);
    }

    public static PlayerStatModifier createPlayerStatModifier(String statName, Double value) {
        PlayerStatModifier modifier = new PlayerStatModifier();
        statMap.get(statName.toLowerCase()).accept(modifier, value);
        return modifier;
    }
}
