package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.Bullet;
import karol.multiplayertest.Player;
import karol.multiplayertest.Vector2;

public class ChaoticPathModifier implements BulletModifier {
    private double timePeriod;
    private double timer;
    private final double timeOffset = 0.8;
    public ChaoticPathModifier(double timePeriod) {
        this.timePeriod = timePeriod;
        timer = timePeriod + (Math.random() * timeOffset) - timeOffset / 2;
    }

    public ChaoticPathModifier(){}

    @Override
    public void onSpawn(Bullet bullet) {
        timer = timePeriod + (Math.random() * timeOffset) - timeOffset / 2;
    }

    public void onUpdate(Bullet bullet, double deltaTime) {
        timer -= deltaTime;
        if (timer > 0) return;
        Vector2 direction = new Vector2(Math.random() - 0.5,Math.random() - 0.5);
        bullet.setDirection(direction);
        timer = timePeriod;

    }

    @Override
    public void onHit(Bullet bullet, Player target) {

    }

    @Override
    public BulletModifier copy() {
        return new ChaoticPathModifier(timePeriod);
    }

    public void setTimePeriod(double timePeriod){
        this.timePeriod = timePeriod;
    }

}
