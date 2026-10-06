package karol.multiplayertest;

import java.util.Vector;

public class Bullet {

    private Vector2 position;
    private Vector2 direction;
    private int speed;
    private int size = 16;
    private String owner;

    public Bullet(Vector2 position, Vector2 direction, int speed, String playerID){
        this.position = position;
        this.direction = direction;
        this.speed = speed;
        this.owner = playerID;
    }


    private double counter = 0;
    private double frequency = 20;
    private double magnitude = 7;
    public void move(double deltaTime){
        counter += deltaTime;
        double angle = direction.getXAngle();
        Vector2 perpendicular = direction.rotateClockwise90();
        perpendicular.multiply(Math.sin(counter * frequency) * magnitude);

        position.x += direction.normalise().x * speed * deltaTime;
        position.y += direction.normalise().y * speed * deltaTime;

        position.x += perpendicular.x;
        position.y += perpendicular.y;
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
