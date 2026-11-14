package karol.multiplayertest.LobbyNetworks;

import karol.multiplayertest.Util.MessageHelper;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.socket.WebSocketSession;

import java.io.IOException;

@RestController
public class LobbyController {

    private final LobbyManager lobbyManager;

    public LobbyController(LobbyManager lobbyManager){
        this.lobbyManager = lobbyManager;
    }

    @PostMapping("/create")
    public String createLobby(){
        System.out.println("lobby created!");
        Lobby lobby = lobbyManager.createLobby();
        lobbyManager.printInfo();
        return lobby.getCode();
    }

    @PostMapping("/join/{code}")
    public String joinLobby(@PathVariable String code){
        System.out.println("joinLobby mapping!");
        return code;
    }

    @PostMapping("/start/{code}/{ownerID}")
    public String startGame(@PathVariable String code, @PathVariable String ownerID) throws IOException {
        Lobby lobby = lobbyManager.getLobbyFromCode(code);
        if (!lobby.getLobbyOwner().equals(ownerID)) return "Not lobby owner";

        for (String playerID : lobby.getPlayerIDs()) {
            WebSocketSession lobbySession = lobby.getPlayerHandler().getSession(playerID);
            //Make all sessions join the game
            Message<String> message = new Message<>(MessageType.GAMESTART, code);
            lobbySession.sendMessage(MessageHelper.convertToTextMessage(message));
        }
        return code;
    }
}
