package karol.multiplayertest.GameHandling.bullet;

import com.fasterxml.jackson.annotation.JsonIgnore;
import karol.multiplayertest.GameHandling.OutOfBoundsChecker;
import karol.multiplayertest.Modifiers.BulletModifier;
import karol.multiplayertest.Player.Player;
import karol.multiplayertest.Core.Updatable;
import karol.multiplayertest.Core.Vector2;

import java.util.ArrayList;
import java.util.List;

public class Bullet implements Updatable {

    private String owner;

    private Vector2 position;
    private Vector2 direction;
    private double age = 0;
    private BulletStats bulletStats;
    private boolean active = false;
    private final BulletPool bulletPool;

    private Vector2 origin;
    private double updateDelay = 0;
    public Bullet(Vector2 position, Vector2 direction, String playerID, BulletPool bulletPool) {
        this.position = position.copy();
        this.direction = direction.copy();
        this.owner = playerID;
        this.bulletPool = bulletPool;
        this.bulletStats = new BulletStats();
    }

    public void attachModifiers(List<BulletModifier> bulletModifiers){
        bulletStats.addModifiers(bulletModifiers);
    }
    public void onSpawn(){
        active = true;
        age = 0;
        origin = position.copy();
        updateDelay = 0;
        bulletStats.setToDefault();
        for (BulletModifier modifier : bulletStats.getModifiers()){
            modifier.onSpawn(this);
        }
    }
    public void move(double deltaTime){


        position.x += direction.normalise().x * bulletStats.getSpeed() * deltaTime;
        position.y += direction.normalise().y * bulletStats.getSpeed() * deltaTime;

    }

    private void onExpire() {
        //needs to create a copy because
        //original gets modified due to children bullets recycling their parents (for creating bullets on death)
        for (BulletModifier modifier : new ArrayList<>(bulletStats.getModifiers())) {
            modifier.onExpire(this);
        }
    }
    public void onHit(Player player){
        for (BulletModifier modifier : bulletStats.getModifiers()){
            modifier.onHit(this, player);
        }
    }

    public void spawnChildBullet(Vector2 childDirection, List<BulletModifier> modifiers) {
        bulletPool.requestBullet(position, childDirection, owner, modifiers);
    }

    public void setPosition(Vector2 position){
        this.position = position.copy();
    }

    public void setDirection(Vector2 direction){
        this.direction = direction.copy();
    }

    public void setOwner(String playerID){
        this.owner = playerID;
    }

    public void setBulletStats(BulletStats bulletStats){
        this.bulletStats = bulletStats.copy();
    }

    public void addUpdateDelay(double updateDelay) {
        this.updateDelay += updateDelay;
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
    public Vector2 getOrigin() {return origin; }

    @JsonIgnore
    public BulletStats getBulletStats(){
        return bulletStats;
    }

    @JsonIgnore
    public double getAge(){
        return age;
    }

    @Override
    public void update(double deltaTime) {
        if (!active) return;
        age += deltaTime;

        move(deltaTime);

        if (age >= updateDelay) {
            for (BulletModifier modifier : bulletStats.getModifiers()) {
                modifier.onUpdate(this, deltaTime);
            }
        }

        if (age >= bulletStats.getLifetime()) {
            if (!OutOfBoundsChecker.isOutOfBounds(position)) onExpire();
            active = false;
        }

        if (!active) {
            bulletPool.deactivateBullet(this);
        } else if (OutOfBoundsChecker.isOutOfBounds(position)) {
            bulletPool.deactivateBullet(this);
        }
    }

    public Bullet clearModifiers(){
        bulletStats.clearModifiers();
        return this;
    }

    public void setActive(boolean state){
        this.active = state;
    }

    public void resetAge(){
        age = 0;
    }
}
