package karol.multiplayertest;

import java.util.ArrayList;

public class Player {

    //PlayerID is uniquely created by playerHandler
    private String playerID;
    private Vector2 position;
    private int speed = 450;
    private int size = 25;
    private int health = 100;

    private boolean canDamage = true;
    private double dmgCooldown = 0.05;
    private double dmgTimer = dmgCooldown;

    private boolean canShoot = true;
    private double shootCooldown = 0.2;
    private double shootTimer = shootCooldown;
    private Vector2 lookDirection;

    //wasd;
    private boolean[] inputsHeld = new boolean[5];

    public Player(String playerID){
        this.playerID = playerID;
        position = new Vector2(300,300);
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

    public int getSpeed(){
        return speed;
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
