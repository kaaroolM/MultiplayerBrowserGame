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

        bulletPool.requestBullet(
                new Vector2(position),
                lookDirection,
                new BulletStats(playerStats.getBulletModifiers()),
                playerID
        );

        canShoot = false;
    }


    public void move_Acceleration(double deltaTime){
        if (!(inputsHeld[0] || inputsHeld[1] || inputsHeld[2] || inputsHeld[3])){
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
        velocity.clampMagnitudeInPlace(playerStats.getMaxSpeed()); //For some reason allows silent acceleration build up when 2 inputs cancel
        velocity.x = Math.clamp(velocity.x,-playerStats.getMaxSpeed() * 2,playerStats.getMaxSpeed() * 2);
        velocity.y = Math.clamp(velocity.y,-playerStats.getMaxSpeed() * 2,playerStats.getMaxSpeed() * 2);

        position.y += velocity.y;
        position.x += velocity.x;

        int mapWidth = 1750;
        int mapHeight = 1050;
        double clampedX = Math.clamp(position.x,0,mapWidth - playerStats.getSize());
        double clampedY = Math.clamp(position.y,0,mapHeight - playerStats.getSize());
        if (clampedX != position.x) velocity.x = -velocity.x * 1.5;
        if (clampedY != position.y) velocity.y = -velocity.y * 1.5;
        position.x  =  clampedX;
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
