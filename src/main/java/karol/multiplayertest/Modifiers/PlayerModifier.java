package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.Bullet;
import karol.multiplayertest.Player.Player;

public interface PlayerModifier {
    void onSpawn(Player player);
    void onDamage(Player player, Bullet hit);
    PlayerModifier copy();
}
