package karol.multiplayertest;

import com.fasterxml.jackson.annotation.JsonIgnore;
import karol.multiplayertest.GameHandling.BulletPool;

import java.util.ArrayList;
import java.util.Objects;

public class Player {

    //PlayerID is uniquely created by playerHandler
    private String playerID;

    private Vector2 position;
    private Vector2 velocity;
    private PlayerStats playerStats = new PlayerStats();

    private boolean canDamage = true;
    private double dmgTimer = playerStats.getDamageCooldown();
    private boolean canShoot = true;
    private double shootTimer = playerStats.getShootCooldown();

    private Vector2 lookDirection;

    //wasd + space;
    private boolean[] inputsHeld = new boolean[5];

    public Player(String playerID){
        this.playerID = playerID;
        position = new Vector2(300,300);
        velocity = new Vector2(0,0);
        lookDirection = new Vector2(0,1);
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
        if (playerStats.getHealth() <= 0) playerStats.setSize(1);
        canDamage = false;
    }

    public void shoot(double deltaTime, BulletPool bulletPool){
        if (playerStats.getHealth() <= 0) return;
        if (!canShoot) {
            shootTimer -= deltaTime;
            if (shootTimer <= 0){
                shootTimer = playerStats.getShootCooldown();
                canShoot = true;
            }
            return;
        };

        bulletPool.requestBullet(new Vector2(position), lookDirection, new BulletStats(playerStats.getBulletModifiers()), playerID );
        canShoot = false;
    }


    public void move_Acceleration(double deltaTime){

        double acceleration = playerStats.getAcceleration();

        //accelerate slower when shooting
        if (inputsHeld[4]) acceleration *= 0.55;

        if (!(inputsHeld[0] || inputsHeld[1] || inputsHeld[2] || inputsHeld[3])){
            //decelerate faster when no WASD inputs
            acceleration *= playerStats.getFrictionMultiplier();
            velocity.x = moveTowards(
                    velocity.x,
                    0,
                    acceleration * deltaTime
            );
            velocity.y = moveTowards(
                    velocity.y,
                    0,
                    acceleration * deltaTime
            );

            velocity.clampMagnitudeInPlace(playerStats.getMaxSpeed());

            position.y += velocity.y;
            position.x += velocity.x;

            int mapWidth = 1750;
            int mapHeight = 1050;
            double halfHitbox = (playerStats.getSize()) / 2.0;
            position.x = Math.clamp(position.x, halfHitbox, mapWidth - halfHitbox);
            position.y = Math.clamp(position.y, halfHitbox, mapHeight - halfHitbox);
            return;
        }

        if (inputsHeld[0]) velocity.y -= acceleration * deltaTime;
        if (inputsHeld[1]) velocity.x -= acceleration * deltaTime;
        if (inputsHeld[2]) velocity.y += acceleration * deltaTime;
        if (inputsHeld[3]) velocity.x += acceleration * deltaTime;

        velocity.clampMagnitudeInPlace(playerStats.getMaxSpeed());

        position.y += velocity.y;
        position.x += velocity.x;

        int mapWidth = 1750;
        int mapHeight = 1050;
        double halfHitbox = (playerStats.getSize() + 2) / 2.0;
        position.x = Math.clamp(position.x, halfHitbox, mapWidth - halfHitbox);
        position.y = Math.clamp(position.y, halfHitbox, mapHeight - halfHitbox);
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

    public void holdInput(char key){
        key = Character.toLowerCase(key);

        switch (key) {
            case 'w':
                inputsHeld[0] = true;
                break;
            case 'a':
                inputsHeld[1] = true;
                break;
            case 's':
                inputsHeld[2] = true;
                break;
            case 'd':
                inputsHeld[3] = true;
                break;
            case ' ':
                inputsHeld[4] = true;
                break;
            default:
                break;
        }
    }

    public void releaseInput(char key){
        key = Character.toLowerCase(key);

        switch (key) {
            case 'w':
                inputsHeld[0] = false;
                break;
            case 'a':
                inputsHeld[1] = false;
                break;
            case 's':
                inputsHeld[2] = false;
                break;
            case 'd':
                inputsHeld[3] = false;
                break;
            case ' ':
                inputsHeld[4] = false;
                break;
            default:
                break;
        }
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
        lookDirection = direction;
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
}
