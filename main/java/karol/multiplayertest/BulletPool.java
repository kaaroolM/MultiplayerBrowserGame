package karol.multiplayertest;

import java.util.Stack;

public class BulletPool {

    private Stack<Bullet> activeBullets;
    private Stack<Bullet> availableBullets;

    public BulletPool(){
        availableBullets = new Stack<>();
        activeBullets = new Stack<>();
    }

}
