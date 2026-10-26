package karol.multiplayertest.StatRegistry;

import karol.multiplayertest.Modifiers.BulletStatModifier;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class BulletStatFactory {

    private static final Map<String, BiConsumer<BulletStatModifier, Double>> statMap;

    static {
        statMap = new HashMap<>();

        statMap.put("Damage", BulletStatModifier::multiplyDamage);
        statMap.put("Speed", BulletStatModifier::multiplySpeed);
        statMap.put("Size", BulletStatModifier::multiplySize);
        statMap.put("Lifetime", BulletStatModifier::multiplyLifetime);
    }

    public static BulletStatModifier createBulletStatModifier(String statName, Double value) {
        BulletStatModifier modifier = new BulletStatModifier();
        statMap.get(statName).accept(modifier, value);
        return modifier;
    }
}
