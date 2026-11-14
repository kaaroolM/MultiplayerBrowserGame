package karol.multiplayertest.Player;

import karol.multiplayertest.Modifiers.PlayerModifier;

import java.util.ArrayList;
import java.util.List;

public class PlayerStats {

    private double maxSpeed;
    private double acceleration;
    private double regeneration;
    private double frictionMultiplier;

    private int size;
    private int maxHealth;
    private int health;

    private double fireRate = 5.0;
    private int multishot = 1;
    private double damageCooldown;

    private final List<PlayerModifier> playerModifiers = new ArrayList<>();

    public PlayerStats() {
        this(800, 3500, 2.4, 25, 100, 100, 0.2, 0.07, 4);
    }

    public PlayerStats(
            double maxSpeed,
            double acceleration,
            double frictionMultiplier,
            int size,
            int maxHealth,
            int health,
            double shootCooldown,
            double damageCooldown,
            double regeneration
    ) {
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.frictionMultiplier = frictionMultiplier;
        this.size = size;
        this.maxHealth = maxHealth;
        this.health = health;
        setShootCooldown(shootCooldown);
        this.damageCooldown = damageCooldown;
        this.regeneration = regeneration;
    }

    public PlayerStats copy() {
        return new PlayerStats(
                maxSpeed,
                acceleration,
                frictionMultiplier,
                size,
                maxHealth,
                health,
                getShootCooldown(),
                damageCooldown,
                regeneration
        );
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public double getAcceleration() {
        return acceleration;
    }

    public void setAcceleration(double acceleration) {
        this.acceleration = acceleration;
    }

    public double getFrictionMultiplier() {
        return frictionMultiplier;
    }

    public void setFrictionMultiplier(double frictionMultiplier) {
        this.frictionMultiplier = frictionMultiplier;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(double maxHealth) {
        this.maxHealth = (int) maxHealth;
        if (health > maxHealth) {
            health = (int) maxHealth;
        }
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.clamp(health, 0, maxHealth);
    }

    public double getShootCooldown() {
        return 1.0 / fireRate;
    }

    public void setShootCooldown(double shootCooldown) {
        if (Double.isFinite(shootCooldown) && shootCooldown > 0) {
            setFireRate(1.0 / shootCooldown);
        }
    }

    /** Returns shots per second. */
    public double getFireRate() {
        return fireRate;
    }

    public int getMultishot() {
        return multishot;
    }

    public void setMultishot(int multishot) {
        this.multishot = Math.clamp(multishot, 1, 32);
    }

    /** Sets shots per second, bounded to practical simulation limits. */
    public void setFireRate(double fireRate) {
        if (!Double.isFinite(fireRate) || fireRate <= 0) return;
        this.fireRate = Math.clamp(fireRate, 0.1, 30.0);
    }

    public double getDamageCooldown() {
        return damageCooldown;
    }

    public double getRegeneration() {
        return regeneration;
    }

    public void setRegeneration(double regeneration) {
        this.regeneration = regeneration;
    }

    public void setDamageCooldown(double damageCooldown) {
        this.damageCooldown = damageCooldown;
    }

    public void setMaxSpeed(Double maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public void applyModifiers(List<PlayerModifier> modifiers, Player player){
        for (PlayerModifier modifier : modifiers) {
            modifier.onSpawn(player);
            playerModifiers.add(modifier);
        }
    }

    public void Debug() {
        System.out.println("maxSpeed=" + maxSpeed);
        System.out.println("acceleration=" + acceleration);
        System.out.println("regeneration=" + regeneration);
        System.out.println("frictionMultiplier=" + frictionMultiplier);
        System.out.println("size=" + size);
        System.out.println("maxHealth=" + maxHealth);
        System.out.println("health=" + health);
        System.out.println("fireRate=" + fireRate);
        System.out.println("damageCooldown=" + damageCooldown);
        System.out.println("playerModifiers=" + playerModifiers);
    }

}
