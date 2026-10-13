package karol.multiplayertest;

import karol.multiplayertest.Modifiers.BulletStatModifier;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class UpgradeRegistry {
    private static Map<String, Upgrade> upgradeMap;

    public static void registerUpgrade(String upgradeName, Upgrade upgrade) {
        upgradeMap.put(upgradeName, upgrade);
    }

    /**
     * When the player picks an upgrade, this will be called.
     * Returns a pre-made Upgrade instance given the upgradeName
     * @param upgradeName
     * @return Upgrade
     */
    public static Upgrade retrieveUpgrade(String upgradeName){
        return upgradeMap.get(upgradeName);
    }
}
