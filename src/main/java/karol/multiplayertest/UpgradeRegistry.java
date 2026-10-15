package karol.multiplayertest;

import karol.multiplayertest.Modifiers.BulletStatModifier;

import java.util.*;
import java.util.function.BiConsumer;

public class UpgradeRegistry {
    private static Map<String, Upgrade> upgradeMap = new HashMap<>();

    private static List<String> upgradeNames = new ArrayList<>();
    public static void registerUpgrade(String upgradeName, Upgrade upgrade) {
        upgradeMap.put(upgradeName, upgrade);
        upgradeNames.add(upgradeName);
    }

    /**
     * When the player picks an upgrade, this will be called.
     * Returns a pre-made Upgrade instance given the upgradeName
     * @return Upgrade
     */
    public static Upgrade retrieveUpgrade(String upgradeName){
        return upgradeMap.get(upgradeName);
    }


    public static Upgrade retrieveRandomUpgrade(){
        Random r = new Random();
        return upgradeMap.get(upgradeNames.get(r.nextInt(upgradeNames.size())));
    }
}
