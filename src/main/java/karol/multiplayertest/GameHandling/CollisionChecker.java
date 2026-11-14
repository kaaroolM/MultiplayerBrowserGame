package karol.multiplayertest.GameHandling;

import karol.multiplayertest.Core.Vector2;

public class CollisionChecker {

    public static boolean collisionCheck_TopLeft(Vector2 position1, int size1,
                                                 Vector2 position2, int size2){
        return  position1.x < position2.x + size2 &&
                position1.x + size1 > position2.x &&
                position1.y < position2.y + size2 &&
                position1.y + size1 > position2.y;

    }

    public static boolean collisionCheck_Center(Vector2 position1, int size1,
                                                 Vector2 position2, int size2){

        return Math.abs(position1.x - position2.x) < (size1 + size2) / 2.0 &&
                Math.abs(position1.y - position2.y) < (size1 + size2) / 2.0;

    }
}
