package karol.multiplayertest.Modifiers;

import karol.multiplayertest.GameHandling.Bullet;
import karol.multiplayertest.Player;
import karol.multiplayertest.PlayerStats;
import org.jspecify.annotations.NonNull;

public class PlayerStatModifier implements PlayerModifier{

        // Stores values to be added to PlayerStats
        private double health;
        private double acceleration;
        private double maxSpeed;
        private double fireRate;

        public PlayerStatModifier() {}

        public PlayerStatModifier(double health, double acceleration,
                                  double maxSpeed, double fireRate) {
            this.health = health;
            this.acceleration = acceleration;
            this.maxSpeed = maxSpeed;
            this.fireRate = fireRate;
        }

        public void addHealth(double value) {
            health += value;
        }

        public void addAcceleration(double value) {
            acceleration += value;
        }

        public void addMaxSpeed(double value) {
            maxSpeed += value;
        }

        public void addFireRate(double value) {
            fireRate += value;
        }

        @Override
        public void onSpawn(@NonNull Player player) {
            PlayerStats stats = player.getPlayerStats();

            stats.setHealth((int) (stats.getHealth() + health));
            stats.setAcceleration(stats.getAcceleration() + acceleration);
            stats.setMaxSpeed(stats.getMaxSpeed() + maxSpeed);

        }

        @Override
        public void onDamage(Player player, Bullet hit) {
        }

        @Override
        public PlayerModifier copy() {
            return new PlayerStatModifier(
                    health,
                    acceleration,
                    maxSpeed,
                    fireRate
            );
        }
}

