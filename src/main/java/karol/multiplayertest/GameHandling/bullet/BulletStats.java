package karol.multiplayertest.GameHandling.bullet;

import karol.multiplayertest.Modifiers.BulletModifier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BulletStats {

    private final static int DEFAULT_SPEED = 520;
    private final static int MAX_SPEED = 1000;
    private final static int DEFAULT_SIZE = 18;
    private final static int DEFAULT_DAMAGE = 10;
    private final static double DEFAULT_LIFETIME = 6.5;

    private int speed;
    private int size;
    private int damage;
    private double lifetime;
    private List<BulletModifier> modifiers;

    public BulletStats() {
        this(DEFAULT_SPEED, DEFAULT_SIZE, DEFAULT_DAMAGE, DEFAULT_LIFETIME, new ArrayList<>());
    }

    public BulletStats(List<BulletModifier> modifiers) {
        this(DEFAULT_SPEED, DEFAULT_SIZE, DEFAULT_DAMAGE, DEFAULT_LIFETIME, modifiers);
    }

    public BulletStats(int speed, int size, int damage, double lifetime, List<BulletModifier> modifiers) {
        this.speed = speed;
        this.size = size;
        this.damage = damage;
        this.lifetime = lifetime;
        this.modifiers = new ArrayList<>(modifiers.size());
        for (BulletModifier modifier : modifiers) {
            this.modifiers.add(modifier.copy());
        }
    }

    public BulletStats copy() {
        return new BulletStats(speed, size, damage, lifetime, modifiers);
    }

    public void setToDefault(){
        this.speed = DEFAULT_SPEED;
        this.size = DEFAULT_SIZE;
        this.damage = DEFAULT_DAMAGE;
        this.lifetime = DEFAULT_LIFETIME;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = Math.min(speed, MAX_SPEED);
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public double getLifetime() {
        return lifetime;
    }

    public void setLifetime(double lifetime) {
        this.lifetime = lifetime;
    }

    public List<BulletModifier> getModifiers() {
        return Collections.unmodifiableList(modifiers);
    }

    public void addModifier(BulletModifier modifier) {
        modifiers.add(modifier.copy());
    }

    public void addModifiers(List<BulletModifier> modifiers) {
        for (BulletModifier modifier : modifiers) {
            this.modifiers.add(modifier.copy());
        }
    }

    public void clearModifiers(){
        modifiers.clear();
    }
}
