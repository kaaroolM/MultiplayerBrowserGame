package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.bullet.Bullet;

public class OrbitModifier implements BulletModifier {
    // Gentle turning rate in radians per second.
    private double frequency = 1.5;

    public OrbitModifier(double frequency) {
        this.frequency = frequency;
    }

    public OrbitModifier(){}

    public void onUpdate(Bullet bullet, double deltaTime) {
        // Gradually turn the existing heading so bullets follow a broad curve
        // while continuing to travel away from their firing position.
        bullet.setDirection(bullet.getDirection().rotated(frequency * deltaTime));
    }

    @Override
    public BulletModifier copy() {
        return new OrbitModifier(frequency);
    }

    public void setFrequency(double frequency) {
        this.frequency = frequency;
    }

}
