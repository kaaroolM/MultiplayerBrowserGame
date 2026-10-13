package karol.multiplayertest.StatRegistry;

import karol.multiplayertest.PlayerStats;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;


public class PlayerStatRegistry {

    //I used a BiConsumer since I will get PlayerStats and value through function arguments
    private static final Map<String, BiConsumer<PlayerStats,Double>> statMap;

    //note for me
    //(playerStats,value) -> playerStats.setMaxHealth(value) is equivalent to PlayerStats::setMaxHealth

    //uses setters for now, but really it should be addMaxHealth, multiply acceleration, etc
    static{
        statMap = new HashMap<>();
        statMap.put("Health", PlayerStats::setMaxHealth);
        statMap.put("Acceleration", PlayerStats::setAcceleration);
        statMap.put("FrictionMultiplier", PlayerStats::setFrictionMultiplier);
        statMap.put("ShootCooldown", PlayerStats::setShootCooldown);
        statMap.put("DamageImmunity", PlayerStats::setDamageCooldown);
        statMap.put("maxSpeed", PlayerStats::setMaxSpeed);

    }

    public static PlayerStats modifyPlayerStat(PlayerStats playerStats, String statName, Double value){
        statMap.get(statName).accept(playerStats,value);
        return playerStats;
    }

}
