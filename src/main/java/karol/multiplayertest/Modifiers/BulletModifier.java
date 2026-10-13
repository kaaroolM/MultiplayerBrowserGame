package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.Bullet;
import karol.multiplayertest.Player;

public interface BulletModifier {
    void onSpawn(Bullet bullet);
    void onUpdate(Bullet bullet, double deltaTime);
    void onHit(Bullet bullet, Player target);
    BulletModifier copy();
}
