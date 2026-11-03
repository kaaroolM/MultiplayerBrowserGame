package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.Bullet;
import karol.multiplayertest.Vector2;

public class OrbitModifier implements BulletModifier {
    private double frequency;
    private double magnitude;

    public OrbitModifier(double frequency, double magnitude) {
        this.frequency = frequency;
        this.magnitude = magnitude;
    }

    public OrbitModifier(){}

    private Vector2 origin;
    private boolean firstUpdate = true;

    @Override
    public void onSpawn(Bullet bullet) {
        firstUpdate = true;
    }

    public void onUpdate(Bullet bullet, double deltaTime) {
        if (firstUpdate) {
            origin = bullet.getPosition().copy();
            firstUpdate = false;
        }

        // Vector from origin to the bullet
        Vector2 radiusVec = bullet.getPosition().subtract(origin);

        // Make direction perpendicular to the radius (choose one)
        Vector2 tangent = radiusVec.rotatedClockwise90().normalise();

        bullet.setDirection(tangent);
    }

    @Override
    public BulletModifier copy() {
        return new OrbitModifier(frequency, magnitude);
    }

}
