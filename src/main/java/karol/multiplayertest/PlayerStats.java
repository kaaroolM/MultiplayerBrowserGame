package karol.multiplayertest;

public class PlayerStats {

    private int maxSpeed;
    private double acceleration;
    private double frictionMultiplier;

    private int size;
    private int maxHealth;
    private int health;

    private double shootCooldown;
    private double damageCooldown;

    public PlayerStats() {
        this(10, 35, 2.4, 25, 100, 100, 0.2, 0.05);
    }

    public PlayerStats(
            int maxSpeed,
            double acceleration,
            double frictionMultiplier,
            int size,
            int maxHealth,
            int health,
            double shootCooldown,
            double damageCooldown
    ) {
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.frictionMultiplier = frictionMultiplier;
        this.size = size;
        this.maxHealth = maxHealth;
        this.health = health;
        this.shootCooldown = shootCooldown;
        this.damageCooldown = damageCooldown;
    }

    public PlayerStats copy() {
        return new PlayerStats(
                maxSpeed,
                acceleration,
                frictionMultiplier,
                size,
                maxHealth,
                health,
                shootCooldown,
                damageCooldown
        );
    }

    public int getMaxSpeed() {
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

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
        if (health > maxHealth) {
            health = maxHealth;
        }
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.clamp(health, 0, maxHealth);
    }

    public double getShootCooldown() {
        return shootCooldown;
    }

    public void setShootCooldown(double shootCooldown) {
        this.shootCooldown = shootCooldown;
    }

    public double getDamageCooldown() {
        return damageCooldown;
    }

    public void setDamageCooldown(double damageCooldown) {
        this.damageCooldown = damageCooldown;
    }

}
