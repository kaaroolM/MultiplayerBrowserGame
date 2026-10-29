package karol.multiplayertest;

import org.jspecify.annotations.NonNull;
import org.springframework.web.socket.WebSocketSession;

import java.util.*;

public class PlayerHandler {

    //PlayerID is the key for players.
    private Map<String, Player> players = new HashMap<>();

    //Session is the key for playerID value.
    private Map<String, WebSocketSession> playerIDSessionMap = new HashMap<>();

    private Stack<String> toRemove = new Stack<>();
    public void removePlayer(String playerID){
        players.remove(playerID);
        playerIDSessionMap.remove(playerID);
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

    public HashSet<Player> getPlayerSet() {
        return new HashSet<>(players.values());
    }

    public int getLobbySize(){return playerIDSessionMap.size();}

    public boolean playerIDExists(String playerID ){
        return playerIDSessionMap.containsKey(playerID);
    }

    public WebSocketSession getSession(String playerID){
        return playerIDSessionMap.get(playerID);
    }

    /*
    Creates an entry to the map which links playerID to player instance within the game
    The playerID must be connected with a session first before creating a game player
     */
    public void createGamePlayer(String playerID){
        if (!playerIDSessionMap.containsKey(playerID))return;
        players.put(playerID, new Player(playerID));
    }
    public void connectSession(String playerID , WebSocketSession session){
        System.out.println("CONNECTED SESSION: " + playerID + ", " + session.getId());
        playerIDSessionMap.put(playerID, session);
    }

    public boolean sessionExists(WebSocketSession session){
        //Note that there could be duplicate sessions under different playerIDs possibly?
        for (WebSocketSession ses : playerIDSessionMap.values() ){
            if (ses == session) return true;
        }
        return false;
    }
    public Set<String> getPlayerIDs(){
        return playerIDSessionMap.keySet();
    }

    //For now this function hopes that there are no duplicate playerID's :3
    public static @NonNull String generatePlayerID(){
        StringBuilder playerID = new StringBuilder();
        int alphabetNum = 26;
        for (int i = 0; i < 5; i ++){
            String capitalLetter = Character.toString('A' + (int)(Math.random() * alphabetNum));
            playerID.append(capitalLetter);
        }
        return  playerID.toString();
    }

    public void disconnectPlayer(String playerID){
        toRemove.add(playerID);
    }

    /**
     * Used by GameManager to avoid ConcurrentModificationException
     */
    public void applyDisconnects(){
        while (!toRemove.isEmpty()){
            String playerID = toRemove.pop();
            players.remove(playerID);
            playerIDSessionMap.remove(playerID);
        }
    }
    public void debug(){

        //I have a feeling that someone joined with a null value()
        for (Map.Entry<String , WebSocketSession> gyatt : playerIDSessionMap.entrySet()){
            if (gyatt.getValue() == null){
                System.out.println("ERROR!!! null value for playerID: " + gyatt.getKey());
                return;
            }

            System.out.println("||DEBUG||   playerID: " + gyatt.getKey() + ", Session: " + gyatt.getValue().getId());
        }
    }
}
