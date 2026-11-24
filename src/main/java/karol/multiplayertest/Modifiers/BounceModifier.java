package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.bullet.Bullet;
import karol.multiplayertest.Player.Player;

public class BounceModifier implements BulletModifier{
    @Override
    public void onSpawn(Bullet bullet) {

    }

    @Override
    public void onUpdate(Bullet bullet, double deltaTime) {

    }

    @Override
    public void onHit(Bullet bullet, Player target) {

    }

    @Override
    public BulletModifier copy() {
        return null;
    }
}
