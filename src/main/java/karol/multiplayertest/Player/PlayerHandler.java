package karol.multiplayertest.Player;


import karol.multiplayertest.Util.MessageHelper;
import karol.multiplayertest.GameHandling.GameManager;
import karol.multiplayertest.LobbyNetworks.Message;
import karol.multiplayertest.LobbyNetworks.MessageType;
import org.jspecify.annotations.NonNull;
import org.springframework.web.socket.WebSocketSession;

import java.io.IOException;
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
    public void createGamePlayer(String playerID, GameManager gameManager){
        if (!playerIDSessionMap.containsKey(playerID))return;
        Player player = new Player(playerID, gameManager.getBulletPool());
        gameManager.registerUpdatable(player);
        players.put(playerID, player);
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
    public void applyDisconnects() throws IOException {

        while (!toRemove.isEmpty()){
            String playerID = toRemove.pop();
            players.remove(playerID);
            playerIDSessionMap.remove(playerID);
            for (WebSocketSession session : playerIDSessionMap.values() ){
                if (!session.isOpen()) continue;
                session.sendMessage(
                        MessageHelper.convertToTextMessage(new Message<String>(MessageType.DISCONNECT, playerID))
                );
            }
        }
    }

}
