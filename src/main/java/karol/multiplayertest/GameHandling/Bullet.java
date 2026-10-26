package karol.multiplayertest.GameHandling;

import com.fasterxml.jackson.annotation.JsonIgnore;
import karol.multiplayertest.BulletStats;
import karol.multiplayertest.Modifiers.BulletModifier;
import karol.multiplayertest.Player;
import karol.multiplayertest.Vector2;

public class Bullet {

    private String owner;

    private Vector2 position;
    private Vector2 direction;
    private double age = 0;
    private BulletStats bulletStats;
    private boolean active = false;

    public Bullet(Vector2 position, Vector2 direction, BulletStats bulletStats, String playerID){
        this.position = position;
        this.direction = direction;
        this.bulletStats = bulletStats;
        this.owner = playerID;

    }
    public void onSpawn(){
        active = true;
        age = 0;
        bulletStats.setToDefault();
        for (BulletModifier modifier : bulletStats.getModifiers()){
            modifier.onSpawn(this);
        }
    }
    public void move(double deltaTime){
        age += deltaTime;

        for (BulletModifier modifier : bulletStats.getModifiers()){
            modifier.onUpdate(this, deltaTime);
        }
        if (age >= bulletStats.getLifetime()) active = false;

        position.x += direction.normalise().x * bulletStats.getSpeed() * deltaTime;
        position.y += direction.normalise().y * bulletStats.getSpeed() * deltaTime;
    }

    public void onHit(Player player){
        for (BulletModifier modifier : bulletStats.getModifiers()){
            modifier.onHit(this, player);
        }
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

    public void setBulletStats(BulletStats bulletStats){
        this.bulletStats = bulletStats;
    }

    public Vector2 getPosition(){
        return position;
    }

    public int getSize() {return bulletStats.getSize(); }

    public String getOwner(){
        return owner;
    }

    @JsonIgnore
    public Vector2 getDirection() {return direction; }

    @JsonIgnore
    public BulletStats getBulletStats(){
        return bulletStats;
    }

    @JsonIgnore
    public double getAge(){
        return age;
    }

    @JsonIgnore
    public boolean isActive(){
        return active;
    }
}
