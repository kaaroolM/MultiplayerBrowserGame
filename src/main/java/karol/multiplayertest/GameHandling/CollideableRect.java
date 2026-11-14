package karol.multiplayertest.GameHandling;

import karol.multiplayertest.Core.Vector2;

public class CollideableRect {

    private Vector2 position;
    private Vector2 size;

    public CollideableRect(Vector2 position, Vector2 size){
        this.position = position;
        this.size = size;
    }

    public Vector2 getSize(){
        return size;
    }

    public Vector2 getPosition(){
        return position;
    }
}
