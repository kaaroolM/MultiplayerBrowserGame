package karol.multiplayertest;

import karol.multiplayertest.Modifiers.BulletModifier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BulletStats {

    private int speed;
    private int size;
    private int damage;
    private List<BulletModifier> modifiers;

    public BulletStats() {
        this(560, 16, 10, new ArrayList<>());
    }

    public BulletStats(int speed, int size, int damage, List<BulletModifier> modifiers) {
        this.speed = speed;
        this.size = size;
        this.damage = damage;
        this.modifiers = new ArrayList<>(modifiers);
    }

    public BulletStats copy() {
        List<BulletModifier> modifierCopies = new ArrayList<>();
        for (BulletModifier modifier : modifiers) {
            modifierCopies.add(modifier.copy());
        }

        return new BulletStats(speed, size, damage, modifierCopies);
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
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

    public List<BulletModifier> getModifiers() {
        return Collections.unmodifiableList(modifiers);
    }

    public void addModifier(BulletModifier modifier) {
        modifiers.add(modifier);
    }
}
