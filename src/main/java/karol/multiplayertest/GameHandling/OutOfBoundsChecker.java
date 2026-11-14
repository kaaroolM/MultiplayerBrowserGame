package karol.multiplayertest.GameHandling;

import karol.multiplayertest.Core.Vector2;

public final class OutOfBoundsChecker {

    private OutOfBoundsChecker() {}

    public static boolean isOutOfBounds(double x, double y) {
        return x < 0 || x > GameManager.MAP_WIDTH
                || y < 0 || y > GameManager.MAP_HEIGHT;
    }

    public static boolean isOutOfBounds(Vector2 position) {
        return isOutOfBounds(position.x, position.y);
    }
}
