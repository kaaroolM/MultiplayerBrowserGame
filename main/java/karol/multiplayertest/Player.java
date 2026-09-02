package karol.multiplayertest;

public class Player {

    private String playerID;
    private Vector2 position;
    private int speed = 450;
    private int size = 25;
    private int health = 100;

    private boolean canDamage = true;
    private double dmgCooldown = 0.05;
    private double dmgTimer = 0.05;

    //wasd;
    private boolean[] inputsHeld = new boolean[4];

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
}
