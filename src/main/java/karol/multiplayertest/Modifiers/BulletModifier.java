package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.Bullet;
import karol.multiplayertest.Player.Player;

public interface BulletModifier {
    default void onSpawn(Bullet bullet) {}
    default void onUpdate(Bullet bullet, double deltaTime) {}
    default void onHit(Bullet bullet, Player target) {}
    BulletModifier copy();
}
