package karol.multiplayertest.StatRegistry;

import karol.multiplayertest.Modifiers.BulletStatModifier;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class BulletStatFactory {

    private static final Map<String, BiConsumer<BulletStatModifier, Double>> statMap;

    static {
        statMap = new HashMap<>();

        statMap.put("damage", BulletStatModifier::multiplyDamage);
        statMap.put("speed", BulletStatModifier::multiplySpeed);
        statMap.put("size", BulletStatModifier::multiplySize);
        statMap.put("lifetime", BulletStatModifier::multiplyLifetime);
    }

    public static BulletStatModifier createBulletStatModifier(String statName, Double value) {
        BulletStatModifier modifier = new BulletStatModifier();
        statMap.get(statName.toLowerCase()).accept(modifier, value);
        return modifier;
    }
}
