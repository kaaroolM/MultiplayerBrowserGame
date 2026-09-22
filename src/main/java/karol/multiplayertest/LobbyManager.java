package karol.multiplayertest;

import org.springframework.stereotype.Service;
import org.springframework.web.socket.WebSocketSession;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LobbyManager {

    private int nextCode = 0;
    //Maps the 4 digit lobby code to the lobby
    private Map<String,Lobby> lobbyCodeMap = new HashMap<>();

    //Maps sessions to the lobby
    private Map<String,Lobby> lobbySessionMap = new HashMap<>();

    private String generateCode(){
        String code;
        do {
            code = String.format("%04d", nextCode);
            nextCode++;
            if (nextCode >= 9999) nextCode = 0;
        }
        while (lobbyCodeMap.containsKey(code));
        return code;
    }

    public Lobby createLobby(){
        String code = generateCode();
        System.out.println("Lobby has been made! code: " + code);

        Lobby lobby = new Lobby(code);
        lobbyCodeMap.put(code,lobby);

        return lobby;
    }

    public void joinLobby(WebSocketSession session, String lobbyCode){
        Lobby lobby = getLobbyFromCode(lobbyCode);
        String sessionID = session.getId();
        lobbySessionMap.put(sessionID, lobby);
        lobby.getPlayerHandler().addPlayer(new Player(sessionID));

        lobby.joinLobby(session);
    }

    public boolean lobbyExists(String code){
        return lobbyCodeMap.containsKey(code);
    }

    public Lobby getLobbyFromCode(String code){
        return lobbyCodeMap.get(code);
    }

    public Lobby getLobbyFromSession(String ID){
        return lobbySessionMap.get(ID);
    }

    public void printInfo(){
        System.out.println(lobbyCodeMap.toString());
    }



}
