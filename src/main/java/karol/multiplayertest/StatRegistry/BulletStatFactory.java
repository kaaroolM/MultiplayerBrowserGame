package karol.multiplayertest.StatRegistry;

import karol.multiplayertest.Modifiers.BulletStatModifier;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class BulletStatFactory {

    private static final Map<String, BiConsumer<BulletStatModifier, Double>> statMap;

    static {
        statMap = new HashMap<>();

        statMap.put("Damage", (BulletStatModifier, value) -> BulletStatModifier.addDamage(value.intValue()));
        statMap.put("Speed", (BulletStatModifier, value) -> BulletStatModifier.addSpeed(value.intValue()));
        statMap.put("Size", (BulletStatModifier, value) -> BulletStatModifier.addSize(value.intValue()));
    }

    public static BulletStatModifier createBulletStatModifier(String statName, Double value) {
        BulletStatModifier modifier = new BulletStatModifier();
        statMap.get(statName).accept(modifier, value);
        return modifier;
    }
}