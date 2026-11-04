package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.Bullet;
import karol.multiplayertest.GameHandling.OutOfBoundsChecker;
import karol.multiplayertest.Player;
import karol.multiplayertest.Vector2;

public class SineWaveModifier implements BulletModifier {
    private double frequency;
    private double magnitude;

    public SineWaveModifier(double frequency, double magnitude) {
        this.frequency = frequency;
        this.magnitude = magnitude;
    }

    public SineWaveModifier(){}

    @Override
    public void onSpawn(Bullet bullet) {

    }

    public void onUpdate(Bullet bullet, double deltaTime) {
        Vector2 perpendicular = bullet.getDirection().rotatedClockwise90();
        double offset = Math.sin(bullet.getAge() * frequency) * magnitude;

        Vector2 sineMovement = perpendicular.multiplyInPlace(offset); //SineMovement is the offset from sine.
        if (OutOfBoundsChecker.isOutOfBounds(bullet.getPosition().x + sineMovement.x, bullet.getPosition().y + sineMovement.y)) return;

        bullet.getPosition().x += sineMovement.x ;
        bullet.getPosition().y += sineMovement.y ;
    }

    @Override
    public void onHit(Bullet bullet, Player target) {

    }

    @Override
    public BulletModifier copy() {
        return new SineWaveModifier(frequency, magnitude);
    }

    public void setFrequency(double frequency){
        this.frequency = frequency;
    }

    public void setMagnitude(double magnitude){
        this.magnitude = magnitude;
    }

}
