package karol.multiplayertest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlayerHandler {

    //PlayerID is the key for players.
    private Map<String, Player> players = new HashMap<>();

    //SessionID is the key for playerID value.
    private Map<String, String> sessionToPlayerID = new HashMap<>();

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

    public String getPlayerID(String sessionID){
        return sessionToPlayerID.get(sessionID);
    }

    public boolean sessionExists(String sessionID){
        return sessionToPlayerID.containsKey(sessionID);
    }

    public void linkSessionToPlayerID(String sessionID, String playerID){
        sessionToPlayerID.put(sessionID, playerID);
    }

    public void removeSession(String sessionID){
        sessionToPlayerID.remove(sessionID);
    }

    //For now this function hopes that there are no duplicate playerID's :3
    public static String generatePlayerID(){
        StringBuilder playerID = new StringBuilder();
        int alphabetNum = 26;
        for (int i = 0; i < 5; i ++){
            String capitalLetter = Character.toString('A' + (int)(Math.random() * alphabetNum));
            playerID.append(capitalLetter);
        }
        return  playerID.toString();
    }
}
