package karol.multiplayertest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlayerHandler {

    private Map<String, Player> players = new HashMap<>();

    public void addPlayer(Player player){
        players.put(player.getPlayerID(),player);
    }

    public void removePlayer(String playerID){
        players.remove(playerID);
    }

    public boolean containsPlayer(String playerID){
        return players.containsKey(playerID);
    }

    public Player getPlayer(String playerID){
        return players.get(playerID);
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players.values());
    }
}
