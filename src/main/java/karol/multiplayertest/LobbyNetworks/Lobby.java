package karol.multiplayertest.LobbyNetworks;

import karol.multiplayertest.GameHandling.GameManager;
import karol.multiplayertest.PlayerHandler;
import org.springframework.web.socket.WebSocketSession;

import java.util.Set;

public class Lobby {

    private String code;
    private PlayerHandler playerHandler;
    private GameManager gameManager;

    private boolean gameStarted = false;
    //PlayerID
    private String lobbyOwner;

    public Lobby(String code){
        this.code = code;
        playerHandler = new PlayerHandler();
        gameManager = new GameManager(playerHandler, this);
    }

    /*
    Creates player instances for the game
    Starts the game loop
     */
    public void startGame(){
        if (gameStarted) return;
        for (String playerID : playerHandler.getPlayerIDs()){
            playerHandler.createGamePlayer(playerID);
        }
        gameManager.startGame();
        gameStarted = true;
    }

    public PlayerHandler getPlayerHandler(){
        return playerHandler;
    }

    public  GameManager getGameManager(){
        return gameManager;
    }

    public String getCode(){
        return code;
    }

    public int getLobbySize(){ return playerHandler.getLobbySize(); }

    public Set<String> getPlayerIDs() { return playerHandler.getPlayerIDs();}

    public void joinLobby(String playerID , WebSocketSession session){
        playerHandler.connectSession(playerID, session);
    }

    public boolean sessionExists(WebSocketSession session){
        return playerHandler.sessionExists(session);
    }
    public void disconnectLobby(String playerID){
        playerHandler.removePlayer(playerID);
    }

    public void disconnectSession(WebSocketSession session){
        //playerHandler.removeSession(session);
    }

    public void setLobbyOwner(String playerID){
        lobbyOwner = playerID;
    }

    public boolean playerExists(String playerID){
        return playerHandler.playerIDExists(playerID);
    }

    public String getLobbyOwner() {
        return lobbyOwner;
    }

    public boolean hasGameStarted(){
        return gameStarted;
    }
}
