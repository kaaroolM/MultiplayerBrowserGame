package karol.multiplayertest;

public interface BulletModifier {
    void onSpawn(Bullet bullet);
    void onUpdate(Bullet bullet, double deltaTime);
    void onHit(Bullet bullet, Player target);
    BulletModifier copy();
}
