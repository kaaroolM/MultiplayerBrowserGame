package karol.multiplayertest.GameHandling.bullet;

import karol.multiplayertest.GameHandling.GameManager;
import karol.multiplayertest.Modifiers.BulletModifier;
import karol.multiplayertest.Core.Vector2;

import java.util.List;
import java.util.Stack;

public class BulletPool {

    private final Stack<Bullet> activeBullets;
    private final Stack<Bullet> availableBullets;
    private final GameManager gameManager;

    public BulletPool(GameManager gameManager) {
        availableBullets = new Stack<>();
        activeBullets = new Stack<>();
        this.gameManager = gameManager;
    }

    public Bullet requestBullet(Vector2 position, Vector2 direction, String playerID){
        return requestBullet(position, direction, playerID, List.of());
    }

    public Bullet requestBullet(Vector2 position, Vector2 direction, String playerID,
                                List<BulletModifier> modifiers){
        Bullet bullet;
        if (!availableBullets.isEmpty()){
            bullet = availableBullets.pop();
            activeBullets.push(bullet);

            bullet.setPosition(position);
            bullet.setDirection(direction);
            bullet.setOwner(playerID);
            bullet.clearModifiers();
        } else {
            bullet = new Bullet(position,direction, playerID, this);
            gameManager.registerUpdatable(bullet);
            activeBullets.push(bullet);
        }

        bullet.attachModifiers(modifiers);
        bullet.onSpawn();
        return bullet;
    }

    public void deactivateBullet(Bullet bullet){
        if (activeBullets.remove(bullet)) {
            availableBullets.push(bullet);
        }
    }

    public void clearBullets(){
        for (Bullet bullet : activeBullets){
            bullet.setActive(false);
            bullet.resetAge();
            availableBullets.push(bullet);
        }
        activeBullets.clear();
    }

    public Stack<Bullet> getActiveBullets(){
        return activeBullets;
    }
}
