package karol.multiplayertest.StatRegistry;

import karol.multiplayertest.PlayerStats;
import karol.multiplayertest.PlayerStatsModifier;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;


public class PlayerStatRegistry {
/*
    //I used a BiConsumer since I will get PlayerStats and value through function arguments
    private static final Map<String, BiConsumer<PlayerStatsModifier,Double>> statMap;

    //note for me
    //(playerStats,value) -> playerStats.setMaxHealth(value) is equivalent to PlayerStats::setMaxHealth

    //uses setters for now, but really it should be addMaxHealth, multiply acceleration, etc
    static{
        statMap = new HashMap<>();
        statMap.put("Health", PlayerStatsModifier::setMaxHealth);
        statMap.put("Acceleration", PlayerStatsModifier::setAcceleration);
        statMap.put("FrictionMultiplier", PlayerStatsModifier::setFrictionMultiplier);
        statMap.put("ShootCooldown", PlayerStatsModifier::setShootCooldown);
        statMap.put("DamageImmunity", PlayerStatsModifier::setDamageCooldown);
        statMap.put("maxSpeed", PlayerStatsModifier::setMaxSpeed);

    }

    public static PlayerStats modifyPlayerStats(PlayerStatsModifier playerStats, String statName, Double value){
        statMap.get(statName).accept(playerStats,value);
        return playerStats;
    }
*/
}
