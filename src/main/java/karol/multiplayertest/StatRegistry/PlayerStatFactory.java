package karol.multiplayertest.StatRegistry;

import karol.multiplayertest.Modifiers.PlayerStatModifier;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class PlayerStatFactory {

    private static final Map<String, BiConsumer<PlayerStatModifier, Double>> statMap = new HashMap<>();

    static {
        statMap.put("Health", PlayerStatModifier::multiplyHealth);
        statMap.put("Acceleration", PlayerStatModifier::multiplyAcceleration);
        statMap.put("MaxSpeed", PlayerStatModifier::multiplyMaxSpeed);
        statMap.put("Size", PlayerStatModifier::multiplySize);
        statMap.put("ShootCooldown", PlayerStatModifier::multiplyShootCooldown);
        statMap.put("DamageCooldown", PlayerStatModifier::multiplyDamageCooldown);
    }

    public static PlayerStatModifier createPlayerStatModifier(String statName, Double value) {
        PlayerStatModifier modifier = new PlayerStatModifier();
        statMap.get(statName).accept(modifier, value);
        return modifier;
    }
}
