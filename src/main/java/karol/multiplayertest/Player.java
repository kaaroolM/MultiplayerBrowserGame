package karol.multiplayertest;

import java.util.ArrayList;

public class Player {

    //PlayerID is uniquely created by playerHandler
    private String playerID;

    private Vector2 position;
    private Vector2 velocity;
    private int max_speed = 10;
    private double acceleration = 35;

    private int size = 25;
    private int health = 100;

    private boolean canDamage = true;
    private double dmgCooldown = 0.05;
    private double dmgTimer = dmgCooldown;
    private boolean canShoot = true;
    private double shootCooldown = 0.2;
    private double shootTimer = shootCooldown;

    private Vector2 lookDirection;

    //wasd + space;
    private boolean[] inputsHeld = new boolean[5];

    public Player(String playerID){
        this.playerID = playerID;
        position = new Vector2(300,300);
        velocity = new Vector2(0,0);
    }

    public void damage (int dmg, double deltaTime){
        if (!canDamage){
            dmgTimer -= deltaTime;
            if (dmgTimer <= 0){
                canDamage = true;
                dmgTimer = dmgCooldown;
            }
            return;
        }
        health -= dmg;
        if (health <= 0) size = 1;
        canDamage = false;
    }

    public void shoot(double deltaTime, BulletPool bulletPool){
        if (health <= 0) return;
        if (!canShoot) {
            shootTimer -= deltaTime;
            if (shootTimer <= 0){
                shootTimer = shootCooldown;
                canShoot = true;
            }
            return;
        };

        bulletPool.requestBullet(new Vector2(position), lookDirection, playerID );
        canShoot = false;
    }

    public void move(double deltaTime){
        /*
        if (inputsHeld[0]) position.y -= getSpeed() * deltaTime;
        if (inputsHeld[1]) position.x -= getSpeed() * deltaTime;
        if (inputsHeld[2]) position.y += getSpeed() * deltaTime;
        if (inputsHeld[3]) position.x += getSpeed() * deltaTime;


         */
        int mapWidth = 1750;
        int mapHeight = 1050;
        position.x  = Math.clamp(position.x,0,mapWidth - size);
        position.y  = Math.clamp(position.y,0,mapHeight - size);
    }

    public void move_Acceleration(double deltaTime){
        if (!(inputsHeld[0] || inputsHeld[1] || inputsHeld[2] || inputsHeld[3])){
            velocity.x = moveTowards(velocity.x, 0, acceleration * deltaTime * 2.4);
            velocity.y = moveTowards(velocity.y, 0, acceleration * deltaTime * 2.4);

            velocity.clampMagnitude(max_speed);

            position.y += velocity.y;
            position.x += velocity.x;

            int mapWidth = 1750;
            int mapHeight = 1050;
            position.x  = Math.clamp(position.x,0,mapWidth - size);
            position.y  = Math.clamp(position.y,0,mapHeight - size);
            return;
        }

        if (inputsHeld[0]) velocity.y -= acceleration * deltaTime;
        if (inputsHeld[1]) velocity.x -= acceleration * deltaTime;
        if (inputsHeld[2]) velocity.y += acceleration * deltaTime;
        if (inputsHeld[3]) velocity.x += acceleration * deltaTime;

        velocity.clampMagnitude(max_speed);

        position.y += velocity.y;
        position.x += velocity.x;

        int mapWidth = 1750;
        int mapHeight = 1050;
        position.x  = Math.clamp(position.x,0,mapWidth - size);
        position.y  = Math.clamp(position.y,0,mapHeight - size);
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

    public Vector2 getVelocity(){
        return velocity;
    }

    public int getSize() { return size; }

    public int getHealth(){ return  health; }

    public void setInputsHeld(ArrayList<Boolean> inputsHeld){
        for (int i = 0; i < this.inputsHeld.length; i++){
            if (inputsHeld.get(i) == null) return;
            this.inputsHeld[i] = inputsHeld.get(i);
        }
    }

    public void setLookDirection(Vector2 direction){
        lookDirection = direction;
    }
}
