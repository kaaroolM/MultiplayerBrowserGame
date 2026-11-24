package karol.multiplayertest.Player;


import karol.multiplayertest.Core.Updatable;
import karol.multiplayertest.Core.Vector2;
import karol.multiplayertest.Upgrade.Upgrade;
import com.fasterxml.jackson.annotation.JsonIgnore;
import karol.multiplayertest.GameHandling.bullet.BulletPool;
import karol.multiplayertest.GameHandling.GameManager;
import karol.multiplayertest.Modifiers.BulletModifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Player implements Updatable{

    //PlayerID is uniquely created by playerHandler
    private final String playerID;

    private final Vector2 position;
    private final Vector2 velocity;
    private final Vector2 lookDirection;

    private final PlayerStats playerStats;
    private final BulletPool bulletPool;
    private boolean canDamage = true;
    private double dmgTimer;
    private boolean canShoot = true;
    private double shootTimer;
    private double regenerationRemainder;

    private List<Upgrade> upgrades = new ArrayList<>();
    //wasd + space;
    private final boolean[] inputsHeld = new boolean[5];

    public Player(String playerID, BulletPool bulletPool){
        this.playerID = playerID;
        this.bulletPool = bulletPool;
        position = new Vector2(300,300);
        velocity = new Vector2(0,0);
        lookDirection = new Vector2(0,1);
        playerStats = new PlayerStats();
        dmgTimer = playerStats.getDamageCooldown();
        shootTimer = playerStats.getShootCooldown();
    }

    @Override
    public void update(double deltaTime) {
        move_Acceleration(deltaTime);
        regenerate(deltaTime);
        if (inputsHeld[4]) shoot(deltaTime);
    }

    public void damage (int dmg, double deltaTime){
        if (!canDamage){
            dmgTimer -= deltaTime;
            if (dmgTimer <= 0){
                canDamage = true;
                dmgTimer = playerStats.getDamageCooldown();
            }
            return;
        }
        playerStats.setHealth(playerStats.getHealth() - dmg);
        canDamage = false;
    }

    public void regenerate(double deltaTime) {
        if (playerStats.getHealth() <= 0 || playerStats.getHealth() >= playerStats.getMaxHealth()) {
            regenerationRemainder = 0;
            return;
        }
        double healing = playerStats.getRegeneration() * deltaTime + regenerationRemainder;
        int wholeHealth = (int) healing;
        regenerationRemainder = healing - wholeHealth;
        if (wholeHealth > 0) playerStats.setHealth(playerStats.getHealth() + wholeHealth);
    }

    public void shoot(double deltaTime){
        if (playerStats.getHealth() <= 0) return;
        if (!canShoot) {
            shootTimer -= deltaTime;
            if (shootTimer > 0) return;
            canShoot = true;
        };

        int bulletCount = playerStats.getMultishot();
        List<BulletModifier> bulletModifiers = getBulletModifiers();
        if (bulletCount == 1) {
            fireBullet(lookDirection, bulletModifiers);
        } else {
            // Spread shots evenly across a 12 degree total arc.
            double spreadRadians = Math.toRadians(12);
            for (int i = 0; i < bulletCount; i++) {
                double angle = -spreadRadians / 2 + spreadRadians * i / (bulletCount - 1);
                fireBullet(lookDirection.rotated(angle), bulletModifiers);
            }
        }

        canShoot = false;
        shootTimer = 1.0 / playerStats.getFireRate();
    }

    private void fireBullet(Vector2 direction, List<BulletModifier> modifiers) {
        bulletPool.requestBullet(new Vector2(position), direction, playerID, modifiers);
    }


    public void move_Acceleration(double deltaTime){
        double maxSpeed = playerStats.getMaxSpeed();
        if (inputsHeld[4]) maxSpeed /= 1.5; //When shooting, slow down the player

        if (!(inputsHeld[0] || inputsHeld[1] || inputsHeld[2] || inputsHeld[3])){
            //if no wasd inputs, decelerate faster
            velocity.x = moveTowards(
                    velocity.x,
                    0,
                    playerStats.getAcceleration() * deltaTime * playerStats.getFrictionMultiplier()
            );
            velocity.y = moveTowards(
                    velocity.y,
                    0,
                    playerStats.getAcceleration() * deltaTime * playerStats.getFrictionMultiplier()
            );
        }
        else{
            if (inputsHeld[0]) velocity.y -= playerStats.getAcceleration() * deltaTime;
            if (inputsHeld[1]) velocity.x -= playerStats.getAcceleration() * deltaTime;
            if (inputsHeld[2]) velocity.y += playerStats.getAcceleration() * deltaTime;
            if (inputsHeld[3]) velocity.x += playerStats.getAcceleration() * deltaTime;
        }
        velocity.clampMagnitudeInPlace(maxSpeed); //For some reason allows silent acceleration build up when 2 inputs cancel
        velocity.x = Math.clamp(velocity.x,- maxSpeed,maxSpeed);
        velocity.y = Math.clamp(velocity.y,- maxSpeed,maxSpeed);

        position.y += velocity.y * deltaTime;
        position.x += velocity.x * deltaTime;

        double clampedX = Math.clamp(position.x,0, GameManager.MAP_WIDTH - playerStats.getSize());
        double clampedY = Math.clamp(position.y,0,GameManager.MAP_HEIGHT - playerStats.getSize());
        if (clampedX != position.x) velocity.x = -velocity.x * 1.5;
        if (clampedY != position.y) velocity.y = -velocity.y * 1.5;
        position.x  = clampedX;
        position.y  = clampedY;
    }

    private double moveTowards(double value, double target, double step) {
        if (Math.abs(target - value) <= step) {
            return target;
        }

        if (value < target) {
            return value + step;
        }

        return value - step;
    }

    public boolean[] getInputsHeld(){
        return inputsHeld;
    }

    public String getPlayerID(){
        return playerID;
    }

    public Vector2 getPosition(){
        return position;
    }

    @JsonIgnore
    public Vector2 getVelocity(){
        return velocity;
    }

    public int getSize() { return playerStats.getSize(); }

    public int getHealth(){ return  playerStats.getHealth(); }

    public int getMaxHealth(){ return  playerStats.getMaxHealth(); }

    public Vector2 getLookDirection(){
        return lookDirection;
    }

    @JsonIgnore
    public PlayerStats getPlayerStats() {
        return playerStats;
    }

    public void setInputsHeld(ArrayList<Boolean> inputsHeld){
        for (int i = 0; i < this.inputsHeld.length; i++){
            if (inputsHeld.get(i) == null) return;
            this.inputsHeld[i] = inputsHeld.get(i);
        }
    }

    public void setLookDirection(Vector2 direction){
        lookDirection.x = direction.x;
        lookDirection.y = direction.y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (!(o instanceof Player player)) return false;

        return Objects.equals(this.playerID, player.playerID);
    }

    public void resetHealth(){
        playerStats.setHealth(playerStats.getMaxHealth());
    }

    public List<BulletModifier> getBulletModifiers(){
        List<BulletModifier> bulletModifiers = new ArrayList<>(List.of());
        for (Upgrade upgrade : upgrades){
            bulletModifiers.addAll(upgrade.copyBulletModifiers());
        }
        return bulletModifiers;
    }

    public void addUpgrade(Upgrade upgrade) {
        if (upgrade != null) {
            upgrades.add(upgrade);
            playerStats.applyModifiers(upgrade.getPlayerModifiers(), this);
        }
    }

}
