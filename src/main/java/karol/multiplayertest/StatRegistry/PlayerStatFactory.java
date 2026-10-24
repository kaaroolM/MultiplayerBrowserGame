package karol.multiplayertest.StatRegistry;

import karol.multiplayertest.Modifiers.*;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class PlayerStatFactory {
    private static final Map<String, BiConsumer<PlayerStatModifier, Double>> statMap;

    static {
        statMap = new HashMap<>();

        statMap.put("Health", (PlayerStatModifier, value) -> PlayerStatModifier.addHealth(value.intValue()));
    }

    public static PlayerStatModifier createPlayerStatModifier(String statName, Double value) {
        PlayerStatModifier modifier = new PlayerStatModifier();
        statMap.get(statName).accept(modifier, value);
        return modifier;
    }
}
