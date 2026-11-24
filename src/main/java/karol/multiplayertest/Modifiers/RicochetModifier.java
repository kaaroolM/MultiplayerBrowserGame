package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.bullet.Bullet;
import karol.multiplayertest.GameHandling.GameManager;
import karol.multiplayertest.GameHandling.OutOfBoundsChecker;

public class RicochetModifier implements BulletModifier {

    private static final int MAX_BOUNCES = 3;
    private int bounces;

    @Override
    public void onSpawn(Bullet bullet) {
        bounces = 0;
    }

    @Override
    public void onUpdate(Bullet bullet, double deltaTime) {
        boolean hitVerticalWall = bullet.getPosition().x < 0 || bullet.getPosition().x > GameManager.MAP_WIDTH;
        boolean hitHorizontalWall = bullet.getPosition().y < 0 || bullet.getPosition().y > GameManager.MAP_HEIGHT;
        if (!OutOfBoundsChecker.isOutOfBounds(bullet.getPosition())) return;
        if (bounces >= MAX_BOUNCES) return;

        if (hitVerticalWall) {
            bullet.getPosition().x = Math.clamp(bullet.getPosition().x, 0, GameManager.MAP_WIDTH);
            bullet.getDirection().x = -bullet.getDirection().x;
        }
        if (hitHorizontalWall) {
            bullet.getPosition().y = Math.clamp(bullet.getPosition().y, 0, GameManager.MAP_HEIGHT);
            bullet.getDirection().y = -bullet.getDirection().y;
        }

        bounces++;
    }

    @Override
    public BulletModifier copy() {
        return new RicochetModifier();
    }
}
