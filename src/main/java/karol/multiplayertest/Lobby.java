package karol.multiplayertest;

import org.springframework.web.socket.WebSocketSession;

import java.util.HashSet;
import java.util.Set;

public class Lobby {

    private String code;
    private PlayerHandler playerHandler;
    private GameManager gameManager;
    private Set<WebSocketSession> sessions = new HashSet<>();
    private WebSocketSession lobbyOwner;

    public Lobby(String code){
        this.code = code;
        playerHandler = new PlayerHandler();
        gameManager = new GameManager(playerHandler, this);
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

    public int getLobbySize(){ return playerHandler.getPlayers().size(); }

    public Set<WebSocketSession> getSessions() { return sessions;}

    public void joinLobby(WebSocketSession session){
        sessions.add(session);
    }

    public void disconnectLobby(WebSocketSession session){
        sessions.remove(session);
    }

    public void setLobbyOwner(WebSocketSession session){
        lobbyOwner = session;
    }

    public WebSocketSession getLobbyOwner() {
        return lobbyOwner;
    }
}
