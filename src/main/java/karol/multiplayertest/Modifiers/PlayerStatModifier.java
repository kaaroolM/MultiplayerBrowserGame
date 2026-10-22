package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.Bullet;
import karol.multiplayertest.Player;
import karol.multiplayertest.PlayerStats;

public class PlayerStatModifier implements PlayerModifier {

    private double maxHealth = 1;
    private double acceleration = 1;
    private double maxSpeed = 1;
    private double size = 1;
    private double shootCooldown = 1;
    private double damageCooldown = 1;

    public void multiplyHealth(double value) { maxHealth *= value; }
    public void multiplyAcceleration(double value) { acceleration *= value; }
    public void multiplyMaxSpeed(double value) { maxSpeed *= value; }
    public void multiplySize(double value) { size *= value; }
    public void multiplyShootCooldown(double value) { shootCooldown *= value; }
    public void multiplyDamageCooldown(double value) { damageCooldown *= value; }

    @Override
    public void onStart(Player player) {
        PlayerStats stats = player.getPlayerStats();
        stats.setMaxHealth(stats.getMaxHealth() * maxHealth);
        stats.setAcceleration(stats.getAcceleration() * acceleration);
        stats.setMaxSpeed(stats.getMaxSpeed() * maxSpeed);
        stats.setSize((int) (stats.getSize() * size));
        stats.setShootCooldown(stats.getShootCooldown() * shootCooldown);
        stats.setDamageCooldown(stats.getDamageCooldown() * damageCooldown);
    }

    @Override
    public void onUpdate(Player player, double deltaTime) { }

    @Override
    public void onDamage(Player player, Bullet hit) { }

    @Override
    public PlayerModifier copy() {
        PlayerStatModifier copy = new PlayerStatModifier();
        copy.maxHealth = maxHealth;
        copy.acceleration = acceleration;
        copy.maxSpeed = maxSpeed;
        copy.size = size;
        copy.shootCooldown = shootCooldown;
        copy.damageCooldown = damageCooldown;
        return copy;
    }
}
