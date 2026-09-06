package karol.multiplayertest;

import java.util.Vector;

public class Bullet {

    private Vector2 position;
    private Vector2 direction;
    private int speed;
    private int size = 10;
    private String owner;

    public Bullet(Vector2 position, Vector2 direction, int speed, String playerID){
        this.position = position;
        this.direction = direction;
        this.speed = speed;
        this.owner = playerID;
    }

    public void move(double deltaTime){
        position.x += direction.normalise().x * speed * deltaTime;
        position.y += direction.normalise().y * speed * deltaTime;
    }

    public void setPosition(Vector2 position){
        this.position = position;
    }

    public void setDirection(Vector2 direction){
        this.direction = direction;
    }

    public void setOwner(String playerID){
        this.owner = playerID;
    }

    public Vector2 getPosition(){
        return position;
    }

    public int getSize() {return size; }

    public String getOwner(){
        return owner;
    }
}
