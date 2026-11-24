package karol.multiplayertest.Modifiers;

import karol.multiplayertest.Core.Vector2;
import karol.multiplayertest.GameHandling.bullet.Bullet;

import java.util.ArrayList;
import java.util.List;

/** Spawns a ring of child bullets when a bullet expires. */
public class SplitOnExpireModifier implements BulletModifier {
    private final int count;
    private boolean canSplit = true;

    public SplitOnExpireModifier(int count) {
        this.count = Math.max(1, count);
    }

    @Override
    public void onExpire(Bullet bullet) {
        if (!canSplit) return;


        List<BulletModifier> childModifiers = new ArrayList<>();
        for (BulletModifier modifier : bullet.getBulletStats().getModifiers()) {
            BulletModifier childModifier = modifier.copy();
            if (childModifier instanceof SplitOnExpireModifier splitModifier) {
                // Keep this modifier on the children, but prevent recursive splitting.
                continue;
                //splitModifier.canSplit = false;
            }
            childModifiers.add(childModifier);
        }
        childModifiers.add(new BulletStatModifier(0.7,0.6,0.5, 0.4));

        Vector2 direction = bullet.getDirection();
        for (int i = 0; i < count; i++) {
            double angle = Math.PI * 2 * i / count;

            //This causes modification error :(
            bullet.spawnChildBullet(direction.rotated(angle), new ArrayList<>(childModifiers));
        }

    }

    @Override
    public BulletModifier copy() {
        SplitOnExpireModifier copy = new SplitOnExpireModifier(count);
        copy.canSplit = canSplit;
        return copy;
    }
}
