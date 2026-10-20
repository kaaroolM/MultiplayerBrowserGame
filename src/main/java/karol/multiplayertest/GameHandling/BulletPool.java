package karol.multiplayertest.GameHandling;

import karol.multiplayertest.BulletStats;
import karol.multiplayertest.Vector2;

import java.util.Stack;

public class BulletPool {

    private Stack<Bullet> activeBullets;
    private Stack<Bullet> availableBullets;

    private int bulletSpeed = 1000;

    public BulletPool(){
        availableBullets = new Stack<>();
        activeBullets = new Stack<>();
    }

    public Bullet requestBullet(Vector2 position, Vector2 direction, BulletStats bulletStats, String playerID){
        if (!availableBullets.isEmpty()){
            Bullet bullet = availableBullets.pop();
            activeBullets.push(bullet);

            bullet.setPosition(position);
            bullet.setDirection(direction);
            bullet.setOwner(playerID);
            bullet.setBulletStats(bulletStats);

            bullet.onSpawn();
            return bullet;
        }

        Bullet bullet = new Bullet(position,direction, bulletStats, playerID);
        activeBullets.push(bullet);

        bullet.onSpawn();
        return bullet;
    }

    public void deactivateBullet(Bullet bullet){
        activeBullets.remove(bullet);
        availableBullets.push(bullet);
    }

    public void clearBullets(){
        for (Bullet bullet : activeBullets){
            availableBullets.push(bullet);
        }
        activeBullets.clear();
    }

    public Stack<Bullet> getActiveBullets(){
        return activeBullets;
    }
}
