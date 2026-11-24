package karol.multiplayertest.GameHandling;

import karol.multiplayertest.GameHandling.bullet.Bullet;
import karol.multiplayertest.Player.Player;

import java.util.List;

public class GameState {

    List<Bullet> bullets;
    List<Player> players;

    public GameState(List<Bullet> bullets, List<Player> players){
        this.bullets = bullets;
        this.players = players;
    }

    public void setGameState(List<Bullet> bullets, List<Player> players){
        this.bullets = bullets;
        this.players = players;
    }

    public List<Bullet> getBullets() {
        return bullets;
    }

    public List<Player> getPlayers() {
        return players;
    }
}
