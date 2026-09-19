package karol.multiplayertest;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LobbyController {

    LobbyManager lobbyManager;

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
}
