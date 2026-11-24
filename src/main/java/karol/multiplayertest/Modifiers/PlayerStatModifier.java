package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.bullet.Bullet;
import karol.multiplayertest.Player.Player;
import karol.multiplayertest.Player.PlayerStats;
import org.jspecify.annotations.NonNull;

public class PlayerStatModifier implements PlayerModifier{

        // Multipliers applied to PlayerStats
        private double health = 1;
        private double acceleration = 1;
        private double maxSpeed = 1;
        private double fireRate = 1;
        private double regeneration = 1;
        private int multishot;

        public PlayerStatModifier() {}

        public PlayerStatModifier(double health, double acceleration,
                                  double maxSpeed, double fireRate) {
            this(health, acceleration, maxSpeed, fireRate, 1);
        }

        public PlayerStatModifier(double health, double acceleration,
                                  double maxSpeed, double fireRate, double regeneration) {
            this.health = health;
            this.acceleration = acceleration;
            this.maxSpeed = maxSpeed;
            this.fireRate = fireRate;
            this.regeneration = regeneration;
        }

        public void multiplyHealth(double value) {
            health *= value;
        }

        public void multiplyAcceleration(double value) {
            acceleration *= value;
        }

        public void multiplyMaxSpeed(double value) {
            maxSpeed *= value;
        }

        public void multiplyFireRate(double value) {
            fireRate *= value;
        }

        public void multiplyRegeneration(double value) {
            regeneration *= value;
        }

        public void addMultishot(double value) {
            multishot += (int) value;
        }

        @Override
        public void onSpawn(@NonNull Player player) {
            PlayerStats stats = player.getPlayerStats();

            stats.setHealth((int) (stats.getHealth() * health));
            stats.setMaxHealth(stats.getMaxHealth() * health);
            stats.setAcceleration(stats.getAcceleration() * acceleration);
            stats.setMaxSpeed(stats.getMaxSpeed() * maxSpeed);
            stats.setFireRate(stats.getFireRate() * fireRate);
            stats.setRegeneration(stats.getRegeneration() * regeneration);
            stats.setMultishot(stats.getMultishot() + multishot);

        }

        @Override
        public void onDamage(Player player, Bullet hit) {
        }

        @Override
        public PlayerModifier copy() {
            PlayerStatModifier copy = new PlayerStatModifier(
                    health,
                    acceleration,
                    maxSpeed,
                    fireRate,
                    regeneration
            );
            copy.multishot = multishot;
            return copy;
        }
}

