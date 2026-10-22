package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.Bullet;
import karol.multiplayertest.Player;

public interface PlayerModifier {
    void onStart(Player player);
    void onUpdate(Player Player, double deltaTime);
    void onDamage(Player player, Bullet hit);
    PlayerModifier copy();
}
