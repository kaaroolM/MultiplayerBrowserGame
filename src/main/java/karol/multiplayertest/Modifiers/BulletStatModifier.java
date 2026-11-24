package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.bullet.BulletStats;
import karol.multiplayertest.GameHandling.bullet.Bullet;

public class BulletStatModifier implements BulletModifier {

    private double speed = 1;
    private double size = 1;
    private double damage = 1;
    private double lifetime = 1;

    public BulletStatModifier() {}

    public BulletStatModifier(double speed, double size, double damage) {
        this.speed = speed;
        this.size = size;
        this.damage = damage;
    }

    public BulletStatModifier(double speed, double size, double damage, double lifetime) {
        this(speed, size, damage);
        this.lifetime = lifetime;
    }

    public void multiplySpeed(double value){
        speed *= value;
    }
    public void multiplyDamage(double value){
        damage *= value;
    }
    public void multiplySize(double value){
        size *= value;
    }
    public void multiplyLifetime(double value){
        lifetime *= value;
    }

    @Override
    public void onSpawn(Bullet bullet) {
        BulletStats bulletStats = bullet.getBulletStats();
        bulletStats.setDamage((int) (bulletStats.getDamage() * damage));
        bulletStats.setSize((int) (bulletStats.getSize() * size));
        bulletStats.setSpeed((int) (bulletStats.getSpeed() * speed));
    }

    @Override
    public BulletModifier copy() {
        return new BulletStatModifier(speed, size, damage, lifetime);
    }
}
