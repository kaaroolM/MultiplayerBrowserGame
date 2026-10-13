package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.Bullet;
import karol.multiplayertest.Player;
import karol.multiplayertest.Vector2;

public class SineWaveModifier implements BulletModifier {
    private double age;
    private double frequency;
    private double amplitude;

    public SineWaveModifier(double frequency, double amplitude) {
        this.frequency = frequency;
        this.amplitude = amplitude;
    }

    @Override
    public void onSpawn(Bullet bullet) {

    }

    public void onUpdate(Bullet bullet, double deltaTime) {
        age += deltaTime;
        Vector2 perpendicular = bullet.getDirection().rotatedClockwise90();
        double offset = Math.sin(age * frequency) * amplitude;
        bullet.setPosition(
                bullet.getPosition().translated(perpendicular.normalise().multiplyInPlace(offset))
        );
    }

    @Override
    public void onHit(Bullet bullet, Player target) {

    }

    @Override
    public BulletModifier copy() {
        return new SineWaveModifier(frequency, amplitude);
    }
}
