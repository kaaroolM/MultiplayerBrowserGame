package karol.multiplayertest.StatRegistry;

import karol.multiplayertest.Modifiers.*;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class PlayerStatFactory {
    private static final Map<String, BiConsumer<PlayerStatModifier, Double>> statMap;

    static {
        statMap = new HashMap<>();

        statMap.put("Health", PlayerStatModifier::multiplyHealth);
        statMap.put("Acceleration", PlayerStatModifier::multiplyAcceleration);
        statMap.put("MaxSpeed", PlayerStatModifier::multiplyMaxSpeed);
        statMap.put("FireRate", PlayerStatModifier::multiplyFireRate);
    }

    public static PlayerStatModifier createPlayerStatModifier(String statName, Double value) {
        PlayerStatModifier modifier = new PlayerStatModifier();
        statMap.get(statName).accept(modifier, value);
        return modifier;
    }
}
