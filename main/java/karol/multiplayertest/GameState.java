package karol.multiplayertest;

import java.util.List;

public class GameState {

    String type = "GAMESTATE";
    List<Bullet> bullets;
    List<Player> players;

    public GameState(List<Bullet> bullets, List<Player> players){
        this.bullets = bullets;
        this.players = players;
    }
}
