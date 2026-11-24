package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.bullet.Bullet;

public class RocketModifier implements BulletModifier {
    private double updateDelay;
    private double acceleration;

    public RocketModifier(double updateDelay, double acceleration) {
        this.updateDelay = updateDelay;
        this.acceleration = acceleration;
    }
    public RocketModifier(){}

    @Override
    public void onSpawn(Bullet bullet) {
        bullet.addUpdateDelay(updateDelay);
    }

    public void onUpdate(Bullet bullet, double deltaTime) {
        bullet.getBulletStats().setSpeed((int) (bullet.getBulletStats().getSpeed() * acceleration));
    }

    @Override
    public BulletModifier copy() {
        return new RocketModifier(updateDelay, acceleration);
    }

    public void setAcceleration(double acceleration) {
        this.acceleration = acceleration;
    }

    public void setUpdateDelay(double updateDelay) {
        this.updateDelay = updateDelay;
    }
}
