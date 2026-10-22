package karol.multiplayertest.Modifiers;

import karol.multiplayertest.BulletStats;
import karol.multiplayertest.GameHandling.Bullet;
import karol.multiplayertest.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BulletStatModifier implements BulletModifier {

    //THIS IS A MODIFIER JUST TO MODIFY bulletStats
    //This is just for storing values to be added to BulletStats
    private double speed;
    private double size;
    private double damage;

    public BulletStatModifier() {}

    public BulletStatModifier(double speed, double size, double damage) {
        this.speed = speed;
        this.size = size;
        this.damage = damage;
    }

    public void addSpeed(double value){
        speed += value;
    }
    public void addDamage(double value){
        damage += value;
    }
    public void addSize(double value){
        size += value;
    }

    @Override
    public void onSpawn(Bullet bullet) {
        BulletStats bulletStats = bullet.getBulletStats();
        bulletStats.setDamage((int) (bulletStats.getDamage() + damage));
        bulletStats.setSize((int) (bulletStats.getSize() + size));
        bulletStats.setSpeed((int) (bulletStats.getSpeed() + speed));
    }

    @Override
    public void onUpdate(Bullet bullet, double deltaTime) {
    }

    @Override
    public void onHit(Bullet bullet, Player target) {
    }

    @Override
    public BulletModifier copy() {
        return new BulletStatModifier(speed, size, damage);
    }
}
